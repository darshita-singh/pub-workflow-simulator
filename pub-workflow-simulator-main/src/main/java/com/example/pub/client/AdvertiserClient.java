package com.example.pub.client;

public class AdvertiserClient {

    public void uploadSegment(String s3Path, byte[] data) {

        String state = callExternalApi();

        // Handle both IN_PROGRESS and FAILED states
        if (state.equals("FAILED")) {
            throw new RuntimeException(
                "Advertiser request to upload file segment failed for " + s3Path
            );
        } else if (!state.equals("IN_PROGRESS")) {
            throw new RuntimeException(
                "Unexpected state returned by advertiser request to upload file segment " + s3Path
            );
        }
    }

    private String callExternalApi() {
        return "FAILED";
    }
}
