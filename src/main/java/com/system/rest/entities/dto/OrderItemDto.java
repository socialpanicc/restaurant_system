package com.system.rest.entities.dto;

public class OrderItemDto {
    private Long id;
    private String dishName;
    private double dishPrice;
    private Long orderId;
    private int quantity;
    private String notes;

    public OrderItemDto(Long id, String dishName, Long orderId, int quantity, String notes, double dishPrice) {
        this.id = id;
        this.dishName = dishName;
        this.orderId = orderId;
        this.quantity = quantity;
        this.notes = notes;
        this.dishPrice=dishPrice;

    }

    public double getDishPrice() {
        return dishPrice;
    }

    public void setDishPrice(double dishPrice) {
        this.dishPrice = dishPrice;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDishName() {
        return dishName;
    }

    public void setDishName(String dishName) {
        this.dishName = dishName;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
