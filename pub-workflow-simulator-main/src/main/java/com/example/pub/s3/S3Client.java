package com.example.pub.s3;

import java.io.IOException;

public class S3Client {

    private final S3Service s3Service;

    public S3Client(S3Service s3Service) {
        this.s3Service = s3Service;
    }

    public byte[] read(String path) throws IOException {
        return s3Service.read(path);
    }
}
