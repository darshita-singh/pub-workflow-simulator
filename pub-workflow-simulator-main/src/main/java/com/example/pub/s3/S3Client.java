package com.example.pub.s3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;

public class S3Client {

    public byte[] read(String path) throws IOException {
        // Simulate reading from S3 by reading from local file system for testing
        if (path.startsWith("s3://")) {
            // Remove s3:// prefix and treat as local path for simulation
            String localPath = path.replaceFirst("s3://[^/]+/", "");
            Path filePath = Paths.get(localPath);
            return Files.readAllBytes(filePath);
        } else {
            throw new IOException("Invalid S3 path: " + path);
        }
    }
}
