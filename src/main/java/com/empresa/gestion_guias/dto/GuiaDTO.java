package com.empresa.gestion_guias.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class GuiaDTO {
    @NotBlank(message = "El número de guía es obligatorio")
    private String numeroGuia;
    @NotBlank(message = "El transportista es obligatorio")
    private String transportista;
    @NotBlank(message = "El destinatario es obligatorio")
    private String destinatario;
    @NotBlank(message = "La dirección de destino es obligatoria")
    private String direccionDestino;
    private String descripcionCarga;
    private Double pesoKg;
    private String estadoGuia;
}