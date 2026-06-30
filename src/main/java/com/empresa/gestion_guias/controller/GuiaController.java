package com.empresa.gestion_guias.controller;

import com.empresa.gestion_guias.dto.GuiaDTO;
import com.empresa.gestion_guias.model.Guia;
import com.empresa.gestion_guias.service.GuiaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/guias")
@RequiredArgsConstructor
public class GuiaController {
    private final GuiaService service;

    @PostMapping
    public ResponseEntity<Guia> crear(@Valid @RequestBody GuiaDTO dto) {
        return ResponseEntity.ok(service.crearGuia(dto));
    }

    @PostMapping("/{id}/subir")
    public ResponseEntity<String> subir(@PathVariable Long id, @RequestParam("file") MultipartFile file) throws IOException {
        return ResponseEntity.ok(service.subirGuiaS3(id, file));
    }

    @GetMapping("/{id}/descargar")
    public ResponseEntity<byte[]> descargar(@PathVariable Long id) throws IOException {
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"guia_" + id + ".pdf\"")
                .body(service.descargarGuiaS3(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        service.eliminarGuia(id);
        return ResponseEntity.ok("Guía eliminada");
    }

    @GetMapping
    public ResponseEntity<List<Guia>> listar() {
        return ResponseEntity.ok(service.listar());
    }
}