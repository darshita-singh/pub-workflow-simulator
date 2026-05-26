package com.example.pub.s3;

import java.io.IOException;

public class S3Client {

    public byte[] read(String path) throws IOException {
        // Simulate a successful S3 read for testing purposes
        return ("Dummy data from S3 for path: " + path).getBytes();
    }
}
