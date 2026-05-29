package com.system.rest.entities.dto;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDateTime;

public class OrderDto {
    private Long id;
    private String status;
    private double totalAmount;
    private Integer tableNumber;
    private String specialRequests;
    private LocalDateTime createdAt;
    private String userName;
    private String userRole;
    private String restaurantName;
    private Long restarauntId;

    public OrderDto(Long id, String status,
                    double totalAmount, Integer tableNumber,
                    String specialRequests, LocalDateTime createdAt,
                    String userName, String userRole, String restaurantName, Long restarauntId) {
        this.id = id;
        this.status = status;
        this.totalAmount = totalAmount;
        this.tableNumber = tableNumber;
        this.specialRequests = specialRequests;
        this.createdAt = createdAt;
        this.userName = userName;
        this.userRole = userRole;
        this.restaurantName = restaurantName;
        this.restarauntId=restarauntId;
    }

    public void setRestarauntId(Long restarauntId) {
        this.restarauntId = restarauntId;
    }

    public Long getRestarauntId() {
        return restarauntId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Integer getTableNumber() {
        return tableNumber;
    }

    public void setTableNumber(Integer tableNumber) {
        this.tableNumber = tableNumber;
    }

    public String getSpecialRequests() {
        return specialRequests;
    }

    public void setSpecialRequests(String specialRequests) {
        this.specialRequests = specialRequests;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserRole() {
        return userRole;
    }

    public void setUserRole(String userRole) {
        this.userRole = userRole;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }
}