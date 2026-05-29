package com.system.rest.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "restaraunt")
public class Restaurant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
            @Column(name = "restaraunt_id")
    Long id;
    @Column(name = "address")
    String address;
    @Column(name = "is_active")
    boolean isActive;
    @Column(name = "name")
    String name;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
