package com.firstProject.web.Service.Images;

import com.firstProject.web.Dto.ImageDto;
import com.firstProject.web.Models.Image;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

public interface iImageService {

    List<ImageDto> addImage (List<MultipartFile> files, String productId);
    List<Image> getAllImages();
    void deleteImage (String id);
    Image getImageById(String id);
    void updateImage(String id, MultipartFile file);

}
