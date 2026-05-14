package com.example.pub.s3;

import java.io.IOException;

public class S3Client {

    public byte[] read(String path) {
        try {
            // Implement S3 read logic here
            return new byte[0];
        } catch (IOException e) {
            throw new RuntimeException("Failed to read from S3", e);
        }
    }
}
