package com.challenge.ms.exception;

public class DataNotFoundException extends RuntimeException {
    public DataNotFoundException(String mensaje) {
        super(mensaje);
    }
}