package com.senai.cantina.exception;

/**
 * Lançada quando um lanche não é encontrado pelo ID informado.
 * Tratada globalmente pelo GlobalExceptionHandler, que a converte em
 * uma resposta HTTP 404.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

}
