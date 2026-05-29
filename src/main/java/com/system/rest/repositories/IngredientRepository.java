package com.system.rest.repositories;

import com.system.rest.entities.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {
    public Ingredient save(Ingredient ingredient);
    public void delete(Ingredient ingredient);

    public Ingredient findByDescription(String description);
    public List<Ingredient> findAll();


}
