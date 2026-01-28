package com.bank.bms.kyc.storage;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class LocalStorageService implements DocumentStorageService {

    private final Path rootPath;

    public LocalStorageService(@Value("${kyc.storage.local.path:uploads/kyc}") String basePath) {
        this.rootPath = Paths.get(basePath).toAbsolutePath().normalize();
        try {
            Files.createDirectories(this.rootPath);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String store(String fileName, InputStream content, String contentType) {
        try {
            String storedName = UUID.randomUUID() + "_" + fileName;
            Path target = rootPath.resolve(storedName);
            Files.copy(content, target, StandardCopyOption.REPLACE_EXISTING);
            return target.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(String storagePath) {
        try {
            Files.deleteIfExists(Paths.get(storagePath));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
