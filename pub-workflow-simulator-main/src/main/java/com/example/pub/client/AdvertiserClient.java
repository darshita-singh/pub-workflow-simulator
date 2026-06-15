package com.example.pub.client;

public class AdvertiserClient {

    public void uploadSegment(String s3Path, byte[] data) {

        String state = callExternalApi();

        // Accept both IN_PROGRESS and FAILED for simulation
        if (!state.equals("IN_PROGRESS") && !state.equals("FAILED")) {
            throw new RuntimeException(
                "Unexpected state returned by advertiser request to upload file segment " + s3Path
            );
        }
    }

    private String callExternalApi() {
        return "FAILED";
    }
}
