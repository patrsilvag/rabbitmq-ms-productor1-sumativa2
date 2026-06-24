package com.example.rabbitmqproductor.services;

import com.example.rabbitmqproductor.config.RabbitMQConfig;
import com.example.rabbitmqproductor.dto.AlertaRequest; // 1. Importa tu DTO
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductorServiceTest {

    @Mock
    private RabbitTemplate rabbitTemplate;

    @InjectMocks
    private ProductorService productorService;

    @Test
    void testEnviarMensaje() {
        // 2. Creamos el objeto de prueba (DTO)
        AlertaRequest alerta = AlertaRequest.builder().nombrePaciente("Test").habitacion("101")
                .colorAlerta("VERDE").estado("PENDIENTE").build();

        // 3. Llamamos al servicio pasando el objeto, no el String
        productorService.enviarMensaje(alerta);

        // 4. Verificamos que el template recibió el objeto
        // Usamos 'eq(alerta)' para verificar que se envió el objeto exacto
        verify(rabbitTemplate, times(1)).convertAndSend(anyString(), eq(alerta));
    }
}
