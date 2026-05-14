package com.example.pub.client;

public class AdvertiserClient {

    public void uploadSegment(String s3Path, byte[] data) {

        String state = callExternalApi();

        // BUG: Only handles IN_PROGRESS
        if (!state.equals("IN_PROGRESS")) {
            throw new com.merkleinc.dat.shared.exception.RetriableActivityException(
                "Unexpected state returned by advertiser request to upload file segment " + s3Path
            );
        }
    }

    private String callExternalApi() {
        return "IN_PROGRESS";
    }

    private String callExternalApi() {
        return "FAILED";
    }
}
