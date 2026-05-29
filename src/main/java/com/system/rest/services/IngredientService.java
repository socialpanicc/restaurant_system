package com.system.rest.services;

import com.system.rest.entities.Ingredient;
import com.system.rest.repositories.IngredientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class IngredientService {
    @Autowired
    private IngredientRepository ingredientRepository;
    public Ingredient addNewIngredient(Ingredient ingredient){
        return ingredientRepository.save(ingredient);
    }
    public Ingredient updateIngredient(Ingredient ingredient){
        Ingredient currentInfredient = ingredientRepository.findById(ingredient.getId()).orElseThrow(() -> new RuntimeException("Ингредиент с id " + ingredient.getId() + " не найден"));
        currentInfredient.setDescription(ingredient.getDescription());
        currentInfredient.setUnit(ingredient.getUnit());
        currentInfredient.setUnitPrice(ingredient.getUnitPrice());
        return ingredientRepository.save(currentInfredient);
    }

    public void deleteIngredient(Ingredient ingredient){
        ingredientRepository.delete(ingredient);
    }
   public List<Ingredient> getAllIngredients(){
        return ingredientRepository.findAll();
   }
   public Ingredient update(Ingredient ingredient){
        Ingredient current = ingredientRepository.findById(ingredient.getId()).orElseThrow(()->new RuntimeException("Ингредиент не найден"));
        return ingredientRepository.save(ingredient);
   }
}
