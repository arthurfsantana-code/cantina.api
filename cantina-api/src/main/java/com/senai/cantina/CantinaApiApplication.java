package com.senai.cantina;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Ponto de entrada da aplicação.
 *
 * API REST para gerenciamento do catálogo de lanches de uma cantina escolar.
 */
@SpringBootApplication
public class CantinaApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(CantinaApiApplication.class, args);
    }

}
