package com.bank.bms.kyc.storage;

import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.UUID;

@Service
public class S3StorageService implements DocumentStorageService {

    @Override
    public String store(String fileName, InputStream content, String contentType) {
        String key = "kyc/" + UUID.randomUUID() + "_" + fileName;
        return "s3://" + key;
    }

    @Override
    public void delete(String storagePath) {
    }
}
