package com.system.rest.controllers;

import com.system.rest.entities.DishComposition;
import com.system.rest.services.DishCompositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dishComposition")
public class DishCompositionController {
    @Autowired
    private DishCompositionService dishCompositionService;
    @PostMapping("/create")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity create(@RequestBody DishComposition composition){
        return ResponseEntity.ok(dishCompositionService.createDishComposition(composition));
    }
    @PostMapping("/delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public void delete(@RequestBody DishComposition composition){
        dishCompositionService.delete(composition);
    }
    @PostMapping("/update")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'SENIOR_STOCKKEEPER')")
    public ResponseEntity update(@RequestBody DishComposition composition){
        return ResponseEntity.ok(dishCompositionService.updateComposition(composition));
    }
}
