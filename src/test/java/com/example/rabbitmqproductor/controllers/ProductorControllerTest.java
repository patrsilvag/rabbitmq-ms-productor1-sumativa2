package com.example.rabbitmqproductor.controllers;

import com.example.rabbitmqproductor.dto.AlertaRequest; // Asegúrate de importar el DTO
import com.example.rabbitmqproductor.services.ProductorService;
import com.fasterxml.jackson.databind.ObjectMapper; // Necesario para convertir a JSON
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductorController.class)
class ProductorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper; // Inyectamos el conversor JSON

    @MockBean
    private ProductorService productorService;

    @Test
    void testPublicarMensajeEndpoint() throws Exception {
        // 1. Creamos el objeto DTO que el controlador espera
        AlertaRequest alerta = AlertaRequest.builder().nombrePaciente("Juan Perez")
                .habitacion("102").colorAlerta("ROJO").signosVitales("Frecuencia Cardiaca 120 bpm")
                .estado("PENDIENTE").build();

        // 2. Convertimos el objeto Java a una cadena JSON
        String jsonAlerta = objectMapper.writeValueAsString(alerta);

        // 3. Enviamos la petición como JSON
        mockMvc.perform(post("/api/productor/enviar").contentType(MediaType.APPLICATION_JSON) // Importante:
                                                                                              // ahora
                                                                                              // es
                                                                                              // JSON
                .content(jsonAlerta)) // Enviamos el JSON serializado
                .andExpect(status().isOk());
    }
}
