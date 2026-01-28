package com.bank.bms.kyc.storage;

import java.io.InputStream;

public interface DocumentStorageService {

    String store(String fileName, InputStream content, String contentType);

    void delete(String storagePath);
}
