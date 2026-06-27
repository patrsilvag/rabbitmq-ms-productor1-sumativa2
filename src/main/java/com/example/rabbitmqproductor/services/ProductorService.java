package com.example.rabbitmqproductor.services;

import com.example.rabbitmqproductor.dto.AlertaRequest;
import com.example.rabbitmqproductor.config.RabbitMQConfig; // Importamos la clase de config
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductorService {

    private final RabbitTemplate rabbitTemplate;

    public void enviarMensaje(AlertaRequest alerta) {
        // Usamos el nombre del Exchange definido en la config
        // El segundo parámetro "" es el routingKey, que en Fanout no se usa
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, "", alerta);

        System.out.println("Enviado al exchange " + RabbitMQConfig.EXCHANGE_NAME + ": "
                + alerta.getNombrePaciente());
    }
}
