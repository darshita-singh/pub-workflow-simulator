package com.example.pub.s3;

import java.io.IOException;

public class S3Client {

    private final String bucketName;

    public S3Client(String bucketName) {
        this.bucketName = bucketName;
    }

    public byte[] read(String key) throws IOException {
        // Implement S3 read logic here
        return new byte[0];
    }
}
