package com.example.rabbitmqproductor.dto; 

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlertaRequest {

    private String nombrePaciente;
    private String habitacion;
    private String colorAlerta;
    private String signosVitales;
    private String estado;
}
