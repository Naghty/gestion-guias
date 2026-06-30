package com.empresa.gestion_guias.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;
import java.io.IOException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class S3Service {
    private final S3Client s3Client;
    @Value("${aws.s3.bucket-name}") private String bucketName;

    public String subirArchivo(MultipartFile file, String numeroGuia) throws IOException {
        String key = "guias/" + numeroGuia + "/" + UUID.randomUUID() + "_" + file.getOriginalFilename();
        s3Client.putObject(PutObjectRequest.builder().bucket(bucketName).key(key).contentType(file.getContentType()).build(),
                RequestBody.fromBytes(file.getBytes()));
        return key;
    }

    public byte[] descargarArchivo(String key) throws IOException {
        return s3Client.getObject(GetObjectRequest.builder().bucket(bucketName).key(key).build()).readAllBytes();
    }

    public void eliminarArchivo(String key) {
        s3Client.deleteObject(DeleteObjectRequest.builder().bucket(bucketName).key(key).build());
    }
}