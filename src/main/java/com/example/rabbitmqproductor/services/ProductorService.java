package com.example.rabbitmqproductor.services;

import com.example.rabbitmqproductor.dto.AlertaRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductorService {

    private final RabbitTemplate rabbitTemplate;

    public void enviarMensaje(AlertaRequest alerta) {
        rabbitTemplate.convertAndSend("micola", alerta);
        // Cambiamos 'mensaje' por 'alerta' para que coincida con el parámetro
        System.out.println("Enviado a RabbitMQ: " + alerta.getNombrePaciente());
    }
}
