package com.blank_space_api.exceptions;

public class CredencialesInvalidasException extends RuntimeException{
    public CredencialesInvalidasException(){
        super("Correo o contraseña incorrectos");
    }
}
