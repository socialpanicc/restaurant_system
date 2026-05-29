package com.system.rest.controllers;

import com.system.rest.entities.Category;
import com.system.rest.services.CategoryService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;
    @PostMapping("/create")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity create(@RequestBody Category category){
        return ResponseEntity.ok(categoryService.create(category));
    }
    @GetMapping("/all")
    public ResponseEntity all(){
        return ResponseEntity.ok(categoryService.getAll());
    }
}
