package com.empresa.gestion_guias.repository;

import com.empresa.gestion_guias.model.Guia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface GuiaRepository extends JpaRepository<Guia, Long> {
    List<Guia> findByTransportistaAndFechaCreacionBetween(String transportista, LocalDate inicio, LocalDate fin);
    List<Guia> findByTransportista(String transportista);
}