package com.example.pub.s3;

import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;

public class S3Client {

    public byte[] read(String path) throws IOException {
        // Simulate reading from S3 by reading from local file system for testing
        Path filePath = Paths.get(path.replace("s3://bucket/", "./local-bucket/"));
        if (!Files.exists(filePath)) {
            throw new IOException("File not found: " + filePath.toString());
        }
        return Files.readAllBytes(filePath);
    }
}
