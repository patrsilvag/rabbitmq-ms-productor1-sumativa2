package com.example.rabbitmqproductor.services;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import com.example.rabbitmqproductor.config.RabbitMQConfig;
import com.example.rabbitmqproductor.dto.AlertaRequest;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductorService {

    private final RabbitTemplate rabbitTemplate;

    public boolean enviarMensaje(AlertaRequest alerta) {
        // 1. Extraer el valor numérico del String
        int bpm = extraerBpm(alerta.getSignosVitales());

        // 2. Aplicar el filtro de 130 bpm
        if (bpm > 130) {
            rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, "", alerta);
            System.out.println(
                    "Alerta CRÍTICA enviada (" + bpm + " bpm): " + alerta.getNombrePaciente());
            return true; // Se envió
        } else {
            System.out.println("Alerta descartada (valor normal: " + bpm + " bpm).");
            return false; // Se descartó
        }
    }

    // Método auxiliar para limpiar el String
    private int extraerBpm(String signos) {
        if (signos == null)
            return 0;
        // Busca cualquier secuencia de números en el string
        Pattern p = Pattern.compile("\\d+");
        Matcher m = p.matcher(signos);
        if (m.find()) {
            return Integer.parseInt(m.group());
        }
        return 0;
    }
}
