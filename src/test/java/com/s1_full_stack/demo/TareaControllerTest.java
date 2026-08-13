package com.s1_full_stack.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TareaControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void listarTareasDebeRetornarOk() {
        var respuesta = restTemplate.getForEntity("/api/tareas", String.class);
        assertEquals(200, respuesta.getStatusCode().value());
    }
}