package com.firstProject.web.Controller;


import com.firstProject.web.Dto.ImageDto;
import com.firstProject.web.Models.Image;
import com.firstProject.web.Response.ApiResponse;
import com.firstProject.web.Service.Images.iImageService;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("${api.prefix}/images")

public class imageController {
    private final iImageService imageService;

    public imageController(iImageService imageService) {
        this.imageService = imageService;
    }


    @PostMapping("/upload")
    public ResponseEntity<ApiResponse> saveImage(@RequestParam("files") List<MultipartFile> files, @RequestParam String productId){
        try {

            List<ImageDto> savedImage = imageService.addImage(files, productId);
            ApiResponse saveImage = new ApiResponse("upload success",savedImage);
            return ResponseEntity.ok(saveImage);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse("upload Failed",e.getMessage()));
        }



    }
    @GetMapping("/image/download/{imageId}")
    public ResponseEntity<ByteArrayResource> downloadImage(@PathVariable String id){
        Image image = imageService.getImageById(id);
        ByteArrayResource springImage = new ByteArrayResource(image.getImage().getData());

        return ResponseEntity.ok().
                contentType(MediaType.parseMediaType(image.getFileType())).
                header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + image.getFileName() + "\"").
                body(springImage);




    }
    @PutMapping("/image/update/{imageId}")
    public ResponseEntity<ApiResponse> updateImage(@PathVariable String imageId, @RequestBody MultipartFile file){
        Image image = imageService.getImageById(imageId);
        if(image != null){
            imageService.updateImage(imageId,file);
            return ResponseEntity.ok().body(new ApiResponse ("your message was updated", null));
        }
        else{
            return ResponseEntity.badRequest()
                    .body(new ApiResponse("Update failed: Invalid image format", null));
        }

    }

}
