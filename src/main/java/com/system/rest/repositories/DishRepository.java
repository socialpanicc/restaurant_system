package com.system.rest.repositories;

import com.system.rest.entities.Dish;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DishRepository extends JpaRepository<Dish, Long> {
    public List<Dish> findByCategoryId(Long id);

    void deleteById(Long id);
}
