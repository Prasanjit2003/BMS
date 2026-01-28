package com.bank.bms.kyc.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KycStorageConfig {

    @Value("${kyc.storage.type:LOCAL}")
    private String storageType;

    @Value("${kyc.storage.local.path:uploads/kyc}")
    private String localPath;

    public String getStorageType() {
        return storageType;
    }

    public String getLocalPath() {
        return localPath;
    }
}
