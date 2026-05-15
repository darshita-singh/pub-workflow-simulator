package com.example.pub.workflow;

import com.example.pub.service.FileUploadService;
import com.example.pub.client.AdvertiserClient;
import com.example.pub.s3.S3Client;

public class PubWorkflowExecutor {

    public void run() {

        String s3Path = "s3://bucket/9aca7bca-e82c-4731-a435-9e539fdbfe73/Integration-9aca7bca-e82c-4731-a435-9e539fdbfe73/M102d2qcb00000_11192025040625.txt";

        FileUploadService service = new FileUploadService(
                new S3Client(),
                new AdvertiserClient()
        );

        try {
            service.uploadFile(s3Path);
        } catch (Exception e) {
            throw new com.xyz.dat.shared.exception.RetriableActivityException("Unable to upload file from '" + s3Path + "'", e);
        }
    }
}
