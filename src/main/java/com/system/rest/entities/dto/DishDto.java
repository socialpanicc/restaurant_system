package com.system.rest.entities.dto;// DishDto.java


import java.util.List;

public class DishDto {
    private Long id;
    private String description;
    private boolean available;
    private String categoryName;
    private Long categoryId;
    private int cookingTime;
    private double price;
    private List<com.system.rest.dto.DishCompositionDto> compositions;

    // Конструкторы
    public DishDto() {}

    public DishDto(Long id, String description, boolean available, String categoryName,
                   Long categoryId, int cookingTime, List<com.system.rest.dto.DishCompositionDto> compositions, double price) {
        this.id = id;
        this.description = description;
        this.available = available;
        this.categoryName = categoryName;
        this.categoryId = categoryId;
        this.cookingTime = cookingTime;
        this.compositions = compositions;
        this.price=price;
    }

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }

    public int getCookingTime() { return cookingTime; }
    public void setCookingTime(int cookingTime) { this.cookingTime = cookingTime; }

    public List<com.system.rest.dto.DishCompositionDto> getCompositions() { return compositions; }
    public void setCompositions(List<com.system.rest.dto.DishCompositionDto> compositions) { this.compositions = compositions; }
}