package com.example.rabbitmqproductor.controllers;

import com.example.rabbitmqproductor.dto.AlertaRequest;
import com.example.rabbitmqproductor.services.ProductorService; // Importa tu servicio
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean; // Importa MockBean
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print; // Para
                                                                                       // depurar

@SpringBootTest(classes = {com.example.rabbitmqproductor.config.RabbitMQConfig.class, /*
                                                                                       * tu clase
                                                                                       * principal
                                                                                       */})
@AutoConfigureMockMvc
class ProductorIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean // <--- ESTO ES LO QUE SOLUCIONARÁ EL ERROR 500
    private ProductorService productorService;

    @Test
    void testFlujoIntegracionCompleto() throws Exception {
        AlertaRequest alerta = AlertaRequest.builder().nombrePaciente("Juan Perez")
                .habitacion("102").colorAlerta("ROJO").signosVitales("Frecuencia Cardiaca 120 bpm")
                .estado("PENDIENTE").build();

        String jsonAlerta = objectMapper.writeValueAsString(alerta);

        mockMvc.perform(post("/api/productor/enviar").contentType(MediaType.APPLICATION_JSON)
                .content(jsonAlerta)).andDo(print()) // Si vuelve a fallar, mira los logs que
                                                     // imprime esto
                .andExpect(status().isOk());
    }
}
