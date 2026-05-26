package com.example.pub.s3;

import java.io.IOException;

public class S3Client {

    public byte[] read(String path) throws IOException {
        // Simulate reading from S3
        // For demonstration, return dummy data
        return ("Dummy data from S3 for path: " + path).getBytes();
    }
}
