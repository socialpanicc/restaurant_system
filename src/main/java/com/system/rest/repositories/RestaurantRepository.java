package com.system.rest.repositories;

import com.system.rest.entities.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
    public List<Restaurant> findAll();
    public Optional<Restaurant> findById(Long id);

}
