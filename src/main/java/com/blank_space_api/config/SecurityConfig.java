package com.blank_space_api.config;

import jakarta.servlet.DispatcherType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final SecretKey llave;

    public SecurityConfig(@Value("${jwt.secreto}") String secreto) {
        byte[] bytes = secreto.getBytes(StandardCharsets.UTF_8);
        if (bytes.length < 32) {
            throw new IllegalStateException(
                    "jwt.secreto debe tener al menos 32 bytes (256 bits) para HS256");
        }
        this.llave = new SecretKeySpec(bytes, "HmacSHA256");
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sesion -> sesion.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(reglas -> reglas
                        // Preflight CORS, documentación Swagger y manejo de errores
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers("/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**").permitAll()
                        .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()

                        // Autenticación pública (solo registro e inicio de sesión)
                        .requestMatchers(HttpMethod.POST,
                                "/api/auth/registro",
                                "/api/auth/login",
                                "/api/auth/olvide-contrasena",
                                "/api/auth/restablecer-contrasena")
                        .permitAll()

                        // Catálogo público (solo lectura)
                        .requestMatchers(HttpMethod.GET,
                                "/api/productos/**",
                                "/api/productos-variantes/**",
                                "/api/imagenes-producto/**",
                                "/api/categorias-prenda/**",
                                "/api/categorias-diseño/**",
                                "/api/colores/**",
                                "/api/tallas/**",
                                "/api/resenas")
                        .permitAll()

                        // Administración del catálogo (crear, editar, eliminar solo ADMIN)
                        .requestMatchers(
                                "/api/productos/**",
                                "/api/productos-variantes/**",
                                "/api/imagenes-producto/**",
                                "/api/categorias-prenda/**",
                                "/api/categorias-diseño/**",
                                "/api/colores/**",
                                "/api/tallas/**")
                        .hasRole("ADMIN")

                        // Solo ADMIN: cambio de estado y listados globales
                        .requestMatchers(HttpMethod.PUT, "/api/pedidos/*/estado").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET,
                                "/api/pedidos",
                                "/api/pedidos/usuario/*",
                                "/api/detalle_pedidos",
                                "/api/detalleenvio",
                                "/api/diseños")
                        .hasRole("ADMIN")

                        // CLIENTE y ADMIN (la propiedad del recurso se valida en @PreAuthorize o en el servicio)
                        .requestMatchers(HttpMethod.POST,
                                "/api/diseños",
                                "/api/pedidos",
                                "/api/detalle_pedidos",
                                "/api/resenas")
                        .hasAnyRole("CLIENTE", "ADMIN")
                        .requestMatchers(HttpMethod.GET,
                                "/api/diseños/mios",
                                "/api/diseños/*",
                                "/api/pedidos/mios",
                                "/api/pedidos/*",
                                "/api/pedidos/*/detalles",
                                "/api/detalle_pedidos/*",
                                "/api/detalleenvio/*")
                        .hasAnyRole("CLIENTE", "ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/detalleenvio/*").hasAnyRole("CLIENTE", "ADMIN")

                        // Todo lo demás (incluye POST/DELETE de detalleenvio, ya sin endpoint)
                        .anyRequest().hasRole("ADMIN"))
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())));
        return http.build();
    }

    @Bean
    public JwtDecoder jwtDecoder() {
        return NimbusJwtDecoder.withSecretKey(llave).build();
    }

    @Bean
    public JwtEncoder jwtEncoder() {
        return NimbusJwtEncoder.withSecretKey(llave).build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {
        JwtGrantedAuthoritiesConverter roles = new JwtGrantedAuthoritiesConverter();
        roles.setAuthoritiesClaimName("rol");
        roles.setAuthorityPrefix("ROLE_");
        JwtAuthenticationConverter convertidor = new JwtAuthenticationConverter();
        convertidor.setJwtGrantedAuthoritiesConverter(roles);
        return convertidor;
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource(@Value("${cors.origenes}") List<String> origenes) {
        CorsConfiguration permisos = new CorsConfiguration();
        permisos.setAllowedOrigins(origenes);
        permisos.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        permisos.setAllowedHeaders(List.of("Authorization", "Content-Type"));
        UrlBasedCorsConfigurationSource fuente = new UrlBasedCorsConfigurationSource();
        fuente.registerCorsConfiguration("/api/**", permisos);
        return fuente;
    }
}