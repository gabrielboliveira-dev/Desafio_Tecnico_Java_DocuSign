package com.desafios.docusign.domain.port;

public interface FileStoragePort {
    String saveFile(byte[] content, String fileName);
    byte[] getFile(String location);
}