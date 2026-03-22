package com.example.test.service;

import org.springframework.web.multipart.MultipartFile;

public interface IStorageService {

    public String uploadFile(MultipartFile multipartFile, String folderName);

    public void deleteFile(String publicId);
}
