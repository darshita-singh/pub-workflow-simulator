package com.example.pub.s3;

import java.io.IOException;

public class S3Client {

    private S3Service s3Service;

    public byte[] read(String path) throws IOException {
        try {
            return s3Service.readFromS3(path);
        } catch (IOException e) {
            throw new IOException("Failed to read from S3: " + e.getMessage(), e);
        }
    }
}
