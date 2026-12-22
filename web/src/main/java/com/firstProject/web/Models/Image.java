package com.firstProject.web.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.bson.types.Binary;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Image")
public class Image {

    @Id
    private String id;
    private String fileName;
    private String fileType;
    private Binary image;
    private String downloadUrl;
    private Product product;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getFileType() { return fileType; }
    public void setFileType(String fileType) { this.fileType = fileType; }

    @JsonIgnore
    public Binary getImage() { return image; }
    public void setImage(Binary image) { this.image = image; }

    public String getDownloadUrl() { return downloadUrl; }
    public void setDownloadUrl(String downloadUrl) { this.downloadUrl = downloadUrl; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
}