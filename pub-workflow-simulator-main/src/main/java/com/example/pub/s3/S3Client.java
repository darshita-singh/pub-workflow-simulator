package com.example.pub.s3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class S3Client {

    public byte[] read(String path) throws IOException {
        // Simulate reading from S3 by reading from local file system for testing
        // In real implementation, this should connect to S3 and fetch the file
        if (path.startsWith("s3://")) {
            String localPath = path.replace("s3://bucket/", "./local-s3/bucket/");
            return Files.readAllBytes(Paths.get(localPath));
        } else {
            return Files.readAllBytes(Paths.get(path));
        }
    }
}
