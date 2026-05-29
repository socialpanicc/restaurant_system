package com.system.rest.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Date;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "`order`")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long id;
    @Column(name = "user_id")
    private Long userId;
    @Column(name = "restaraunt_id")
    private Long restarauntId;
    @Column(name = "status")
    private String status;
    @Column(name = "order_source")
    private String orderSource;
    @Column(name="total_amount")
    private double totalAmount;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private Date updatedAt;
    @Column (name = "table_number")
    private int tableNumber;
    @Column(name = "special_requests")
    private String requests;
    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", insertable = false, updatable = false)
    private User user;
    @ManyToOne
    @JoinColumn(name = "restaraunt_id", referencedColumnName = "restaraunt_id", insertable = false, updatable = false)
    private Restaurant restaraunt;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Restaurant getRestaraunt() {
        return restaraunt;
    }

    public void setRestaraunt(Restaurant restaraunt) {
        this.restaraunt = restaraunt;
    }

    public Long getId() {
        return id;
    }
    @PrePersist
    protected void onCreate(){
        this.orderSource="CASHIER";
        this.status="Подтвержден";
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getRestarauntId() {
        return restarauntId;
    }

    public void setRestarauntId(Long restarauntId) {
        this.restarauntId = restarauntId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getOrderSource() {
        return orderSource;
    }

    public void setOrderSource(String orderSource) {
        this.orderSource = orderSource;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }

    public String getRequests() {
        return requests;
    }

    public void setRequests(String requests) {
        this.requests = requests;
    }
}
