package com.example.pub.s3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;

public class S3Client {

    public byte[] read(String path) throws IOException {
        // Simulate S3 read by reading from local file system for testing
        if (path.startsWith("s3://")) {
            String localPath = path.replace("s3://bucket/", "./local-s3/bucket/");
            Path filePath = Paths.get(localPath);
            return Files.readAllBytes(filePath);
        } else {
            Path filePath = Paths.get(path);
            return Files.readAllBytes(filePath);
        }
    }
}
