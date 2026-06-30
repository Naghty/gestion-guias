package com.empresa.gestion_guias.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "guias")
@Data
public class Guia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String numeroGuia;
    @Column(nullable = false)
    private String transportista;
    @Column(nullable = false)
    private String destinatario;
    @Column(nullable = false)
    private String direccionDestino;
    private String descripcionCarga;
    private Double pesoKg;
    @Column(nullable = false)
    private LocalDate fechaCreacion;
    private String estadoGuia;
    private String s3Key;

    @PrePersist
    public void prePersist() {
        if (this.fechaCreacion == null) this.fechaCreacion = LocalDate.now();
        if (this.estadoGuia == null) this.estadoGuia = "PENDIENTE";
    }
}