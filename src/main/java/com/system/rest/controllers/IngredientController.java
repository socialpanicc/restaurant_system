package com.system.rest.controllers;

import com.system.rest.entities.Ingredient;
import com.system.rest.services.IngredientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ingredients")
public class IngredientController {
    @Autowired
    private IngredientService ingredientService;
    @GetMapping("/allIngredients")
    public ResponseEntity getAllingredients(){
        return ResponseEntity.ok(ingredientService.getAllIngredients());
    }
    @PostMapping("/delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public void deleteIngredient(@RequestBody Ingredient ingredient){
        ingredientService.deleteIngredient(ingredient);
    }
    @PostMapping("/create")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public void create(@RequestBody Ingredient ingredient){
        ingredientService.addNewIngredient(ingredient);
    }
    @PostMapping("/update")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'SENIOR_STOCKKEEPER')")
    public Ingredient update(@RequestBody Ingredient ingredient){
        return ingredientService.update(ingredient);
    }
}
