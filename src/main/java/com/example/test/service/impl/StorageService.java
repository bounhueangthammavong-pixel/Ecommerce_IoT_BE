package com.example.test.service.impl;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.test.service.IStorageService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
public class StorageService implements IStorageService {

    private static final Logger log = LoggerFactory.getLogger(StorageService.class);

    @Autowired
    private Cloudinary cloudinary;

    /**
     * Upload file lên Cloudinary.
     * @param multipartFile file cần upload
     * @param folderName    tên folder trên Cloudinary (vd: "products-image/1", "brand-logo/2")
     * @return URL công khai của ảnh sau khi upload, null nếu có lỗi
     */
    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public String uploadFile(MultipartFile multipartFile, String folderName) {
        try {
            byte[] fileBytes = multipartFile.getBytes();

            Map<?, ?> uploadResult = cloudinary.uploader().upload(fileBytes, ObjectUtils.asMap(
                    "folder", folderName,
                    "resource_type", "auto"
            ));

            String url = (String) uploadResult.get("secure_url");
            log.info("Uploaded file to Cloudinary: {}", url);
            return url;

        } catch (IOException e) {
            log.error("Unable to upload file to Cloudinary: {}", e.getMessage());
        }
        return null;
    }

    /**
     * Xóa file khỏi Cloudinary.
     * @param publicId public_id trên Cloudinary (thường là "folder/filename_without_extension")
     */
    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteFile(String publicId) {
        try {
            cloudinary.uploader().destroy(publicId, ObjectUtils.asMap("resource_type", "image"));
            log.info("Deleted file from Cloudinary: {}", publicId);
        } catch (IOException e) {
            log.error("Unable to delete file from Cloudinary: {}", e.getMessage());
        }
    }
}
