package com.empresa.gestion_guias.service;

import com.empresa.gestion_guias.dto.GuiaDTO;
import com.empresa.gestion_guias.model.Guia;
import com.empresa.gestion_guias.repository.GuiaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GuiaService {
    private final GuiaRepository repo;
    private final S3Service s3Service;

    public Guia crearGuia(GuiaDTO dto) {
        Guia g = new Guia();
        g.setNumeroGuia(dto.getNumeroGuia());
        g.setTransportista(dto.getTransportista());
        g.setDestinatario(dto.getDestinatario());
        g.setDireccionDestino(dto.getDireccionDestino());
        g.setDescripcionCarga(dto.getDescripcionCarga());
        g.setPesoKg(dto.getPesoKg());
        return repo.save(g);
    }

    public String subirGuiaS3(Long id, MultipartFile file) throws IOException {
        Guia g = repo.findById(id).orElseThrow();
        String key = s3Service.subirArchivo(file, g.getNumeroGuia());
        g.setS3Key(key);
        repo.save(g);
        return key;
    }

    public byte[] descargarGuiaS3(Long id) throws IOException {
        return s3Service.descargarArchivo(repo.findById(id).orElseThrow().getS3Key());
    }

    public void eliminarGuia(Long id) {
        Guia g = repo.findById(id).orElseThrow();
        if (g.getS3Key() != null) s3Service.eliminarArchivo(g.getS3Key());
        repo.deleteById(id);
    }

    public List<Guia> listar() { return repo.findAll(); }
}