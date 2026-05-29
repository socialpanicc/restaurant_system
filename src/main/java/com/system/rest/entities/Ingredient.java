package com.system.rest.entities;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

@Data
@Table(name = "ingredient")
@Entity
@Builder
public class Ingredient {
    @Id
    @Column(name = "ingredient_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(name="description")
    String description;
    @Column(name = "unit_price")
    double unitPrice;
    @Column(name="unit")
    String unit;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}
