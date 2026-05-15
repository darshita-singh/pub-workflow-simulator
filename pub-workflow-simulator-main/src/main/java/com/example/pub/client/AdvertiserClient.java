package com.example.pub.client;

public class AdvertiserClient {

    public void uploadSegment(String s3Path, byte[] data) {

        String state = callExternalApi();

        // BUG: Only handles IN_PROGRESS
        if (!state.equals("IN_PROGRESS")) {
            throw new RuntimeException(
            throw new com.xyz.dat.shared.exception.RetriableActivityException(
            );
        }
    }
        // Handle other states
        // ...

    private String callExternalApi() {
        return "FAILED";
    }
}
