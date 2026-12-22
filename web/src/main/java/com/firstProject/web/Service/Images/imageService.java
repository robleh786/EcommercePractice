package com.firstProject.web.Service.Images;

import com.firstProject.web.Dto.ImageDto;
import com.firstProject.web.Models.Image;
import com.firstProject.web.Models.Product;
import com.firstProject.web.Repository.imageRepository;
import com.firstProject.web.Service.Products.ProductService;
import org.bson.types.Binary;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

@Service
public class imageService implements iImageService {

    private final imageRepository imageRepository;
    private final ProductService productService;

    public imageService(imageRepository imageRepository, ProductService productService) {
        this.imageRepository = imageRepository;
        this.productService = productService;
    }

    @Override
    public List<ImageDto> addImage(List<MultipartFile> files, String productId) {
        Product product = productService.GetProductById(productId);
        List<ImageDto> savedImagesDtos = new ArrayList<>();
        for(MultipartFile file: files){
            Image image = new Image();
            image.setFileName(file.getOriginalFilename());
            image.setFileType(file.getContentType());
            try {
                image.setImage(new Binary(file.getBytes()));

            } catch (IOException e) {
                throw new RuntimeException("Failed to read file bytes", e);
            }
            String buildDownloadUrl ="api/v1/images/image/download";
            String downloadUrl = buildDownloadUrl + image.getId();
            image.setDownloadUrl(downloadUrl);
            image.setProduct(product);
            imageRepository.save(image);
            ImageDto imageDto = new ImageDto();
            imageDto.setImageId(image.getId());
            imageDto.setDownloadUrl(downloadUrl);
            imageDto.setImageName(image.getFileName());
            savedImagesDtos.add(imageDto);

        }

        return savedImagesDtos;
    }

    @Override
    public List<Image> getAllImages() {
        return imageRepository.findAll();
    }

    @Override
    public void deleteImage(String id) {
        imageRepository.deleteById(id);
    }

    @Override
    public void updateImage(String imageId, MultipartFile file) {
        Image image = getImageById(imageId);
        image.setFileName(file.getOriginalFilename());
        image.setFileType(file.getContentType());
        try {
            image.setImage(new Binary(file.getBytes()));
        } catch (IOException e) {
            throw new RuntimeException("Failed to read file bytes", e);
        }
        imageRepository.save(image);
    }

    @Override
    public Image getImageById(String id) {
        return imageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("could not find image"));
    }

}