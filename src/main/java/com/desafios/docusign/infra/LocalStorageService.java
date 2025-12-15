package com.desafios.docusign.infra;

import com.desafios.docusign.domain.port.FileStoragePort;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class LocalStorageService implements FileStoragePort {

    private final Map<String, byte[]> mockDisk = new HashMap<>();

    @Override
    public String saveFile(byte[] content, String fileName) {
        String uniqueId = UUID.randomUUID().toString() + "_" + fileName;
        mockDisk.put(uniqueId, content);
        return uniqueId;
    }

    @Override
    public byte[] getFile(String location) {
        return mockDisk.get(location);
    }
}