package com.system.rest.services;

import com.system.rest.entities.DishComposition;
import com.system.rest.repositories.DishCompositionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

@Service
public class DishCompositionService {
    @Autowired
    private DishCompositionRepository dishCompositionRepository;
    public DishComposition createDishComposition(DishComposition composition){
        return dishCompositionRepository.save(composition);
    }
    public void delete(DishComposition dishComposition){
        dishCompositionRepository.delete(dishComposition);
    }
    public DishComposition updateComposition(DishComposition composition){
        DishComposition currentComposition = dishCompositionRepository.findById(composition.getId()).orElseThrow(() -> new RuntimeException("Состав блюда с id " + composition.getId() + " не найден"));
        currentComposition.setQuantity(composition.getQuantity());
        currentComposition.setDishId(composition.getDishId());
        currentComposition.setIngredientId(composition.getIngredientId());
        return dishCompositionRepository.save(currentComposition);

    }
}
