package com.system.rest.controllers;

import com.system.rest.entities.Dish;
import com.system.rest.services.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dishes")
public class DishController {
    @Autowired
    private DishService dishService;
    @GetMapping("/allDishes")
    public ResponseEntity getAllDishes(){
        return ResponseEntity.ok(dishService.getAllDishesWithCompositions());
    }
    @GetMapping("/dish")
    public ResponseEntity getDish(@RequestParam Long id){
        return ResponseEntity.ok(dishService.getDishWithCompositions(id));
    }
    @GetMapping("/dishesByCategory")
    public ResponseEntity getDishesByCategory(@RequestParam Long id){
        return ResponseEntity.ok(dishService.getDishesByCategory(id));
    }
    @PostMapping("/create")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity create(@RequestBody Dish dish){
        return ResponseEntity.ok(dishService.create(dish));
    }
    @PostMapping("/update")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity update(@RequestBody Dish dish){
        return ResponseEntity.ok(dishService.update(dish));
    }
    @PostMapping("/delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public void delete(@RequestParam Long id){

        dishService.delete(id);
    }
}
