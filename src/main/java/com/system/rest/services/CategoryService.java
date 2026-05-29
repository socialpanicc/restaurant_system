package com.system.rest.services;

import com.system.rest.entities.Category;
import com.system.rest.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    public Category create(Category category){
        return categoryRepository.save(category);
    }
    public List<Category> getAll(){
        return categoryRepository.findAll();
    }
}
