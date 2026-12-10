package com.blank_space_api.service;

import com.blank_space_api.model.Rol;
import com.blank_space_api.dto.LoginRequest;
import com.blank_space_api.dto.RegistroRequest;
import com.blank_space_api.exceptions.RecursoNoEncontradoException;
import com.blank_space_api.exceptions.ReglaDeNegocioException;
import com.blank_space_api.model.Usuario;
import com.blank_space_api.exceptions.CredencialesInvalidasException;
import com.blank_space_api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
public class AuthService {

    private final SecureRandom random = new SecureRandom();

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, TokenService tokenService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    public Usuario registrar(RegistroRequest request) {
        if (usuarioRepository.existsByCorreo(request.correo())) {
            throw new ReglaDeNegocioException("Ya existe una cuenta con el correo " + request.correo());
        }
        Usuario usuario = new Usuario();
        usuario.setNombreCompleto(request.nombreCompleto());
        usuario.setCorreo(request.correo());
        usuario.setContrasena(passwordEncoder.encode(request.contrasena()));
        usuario.setRol(Rol.CLIENTE);
        return usuarioRepository.save(usuario);
    }

    public String login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByCorreo(request.correo())
                .orElseThrow(() -> new CredencialesInvalidasException());
        if (!passwordEncoder.matches(request.contrasena(), usuario.getContrasena())) {
            throw new CredencialesInvalidasException();
        }
        return tokenService.generar(usuario);
    }

    public Usuario buscarPorCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe una cuenta con el correo " + correo));
    }

    public void solicitarRecuperacion(String correo) {
        usuarioRepository.findByCorreoIgnoreCase(correo.trim()).ifPresent(usuario -> {
            String codigo = String.format("%06d", random.nextInt(1_000_000));
            usuario.setResetCodigo(codigo);
            usuario.setResetExpira(LocalDateTime.now().plusMinutes(15));
            usuarioRepository.save(usuario);

            enviarCorreoCodigo(usuario.getCorreo(), codigo);
        });
    }

    public void restablecerContrasena(String correo, String codigo, String nuevaContrasena) {
        Usuario usuario = usuarioRepository.findByCorreoIgnoreCase(correo.trim())
                .orElseThrow(() -> new ReglaDeNegocioException("Código inválido o expirado."));

        boolean codigoValido = usuario.getResetCodigo() != null
                && usuario.getResetCodigo().equals(codigo.trim())
                && usuario.getResetExpira() != null
                && usuario.getResetExpira().isAfter(LocalDateTime.now());

        if (!codigoValido) {
            throw new ReglaDeNegocioException("Código inválido o expirado.");
        }

        usuario.setContrasena(passwordEncoder.encode(nuevaContrasena));
        usuario.setResetCodigo(null);
        usuario.setResetExpira(null);
        usuarioRepository.save(usuario);
    }



    @Value("${BREVO_API_KEY}")
    private String brevoApiKey;

    @Value("${BREVO_SENDER_EMAIL}")
    private String senderEmail;

    private void enviarCorreoCodigo(String destino, String codigo) {
        try {
            String json = """
                {
                  "sender": { "name": "Blank Space", "email": "%s" },
                  "to": [{ "email": "%s" }],
                  "subject": "Código para restablecer tu contraseña",
                  "htmlContent": "<p>Tu código de recuperación es: <strong>%s</strong></p><p>Expira en 15 minutos.</p>"
                }
                """.formatted(senderEmail.trim(), destino.trim(), codigo);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.brevo.com/v3/smtp/email"))
                    .header("api-key", brevoApiKey.trim())
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = HttpClient.newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() >= 400) {
                System.err.println("Error de Brevo (" + response.statusCode() + "): " + response.body());
                throw new RuntimeException("Error de Brevo (" + response.statusCode() + "): " + response.body());
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("No se pudo enviar el correo de recuperación.", e);
        }
    }

}