package com.system.rest.repositories;

import com.system.rest.entities.DishComposition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DishCompositionRepository extends JpaRepository<DishComposition, Long> {
    public List<DishComposition> findByDishIdIn(List<Long> ids);
    public List<DishComposition> findByDishId(Long id);
}
