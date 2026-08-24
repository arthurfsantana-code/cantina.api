package com.senai.cantina;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Teste de contexto: garante que a aplicação sobe corretamente com
 * todos os beans configurados (Controller, Service, Repository).
 */
@SpringBootTest
class CantinaApiApplicationTests {

    @Test
    void contextLoads() {
        // Se o contexto do Spring subir sem exceções, o teste passa.
    }

}
