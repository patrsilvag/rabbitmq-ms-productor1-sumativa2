package com.example.rabbitmqproductor.controllers;

import com.example.rabbitmqproductor.dto.AlertaRequest; // Asegúrate de tener este DTO
import com.example.rabbitmqproductor.services.ProductorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productor")
@RequiredArgsConstructor
public class ProductorController {

    private final ProductorService productorService;

    @PostMapping("/enviar")
    public ResponseEntity<String> publicarMensaje(@RequestBody AlertaRequest alerta) {
        boolean esCritica = productorService.enviarMensaje(alerta);

        if (esCritica) {
            return ResponseEntity.ok("Alerta crítica enviada a la cola exitosamente.");
        } else {
            return ResponseEntity.status(org.springframework.http.HttpStatus.ACCEPTED)
                    .body("Alerta recibida, pero descartada por no ser crítica.");
        }
    }
}
