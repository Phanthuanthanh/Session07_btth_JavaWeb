package com.restaurant.btth.model;

import org.springframework.web.multipart.MultipartFile;

public class DailyDishDTO {
    private String name;
    private String category;
    private MultipartFile bannerFile;

    public DailyDishDTO() {
    }

    public DailyDishDTO(String name, String category) {
        this.name = name;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public MultipartFile getBannerFile() {
        return bannerFile;
    }

    public void setBannerFile(MultipartFile bannerFile) {
        this.bannerFile = bannerFile;
    }

    @Override
    public String toString() {
        return "DailyDishDTO{" +
                "name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", bannerFile=" + (bannerFile != null ? bannerFile.getOriginalFilename() : "null") +
                '}';
    }
}

