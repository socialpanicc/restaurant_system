package com.system.rest.services;

import com.system.rest.entities.Dish;
import com.system.rest.entities.DishComposition;
import com.system.rest.entities.dto.DishDto;
import com.system.rest.entities.dto.DishMapper;
import com.system.rest.repositories.DishCompositionRepository;
import com.system.rest.repositories.DishRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DishService {
    @Autowired
    private DishCompositionRepository compositionRepository;
    @Autowired
    private DishRepository dishRepository;
    @Autowired
    private DishMapper dishMapper;

    public List<DishDto> getAllDishesWithCompositions() {
        // Получаем все блюда
        List<Dish> dishes = dishRepository.findAll();

        if (dishes.isEmpty()) {
            return List.of();
        }

        // Собираем ID всех блюд
        List<Long> dishIds = dishes.stream()
                .map(Dish::getId)
                .collect(Collectors.toList());

        // Получаем все составы для этих блюд одним запросом
        List<DishComposition> allCompositions = compositionRepository.findByDishIdIn(dishIds);

        // Группируем составы по dishId
        Map<Long, List<DishComposition>> compositionsByDishId = allCompositions.stream()
                .collect(Collectors.groupingBy(DishComposition::getDishId));

        // Устанавливаем составы каждому блюду
        dishes.forEach(dish ->
                dish.setDishCompositions(compositionsByDishId.getOrDefault(dish.getId(), List.of()))
        );

        // Теперь вызываем toDtoList с одним параметром - списком блюд
        return dishMapper.toDtoList(dishes);
    }

    public DishDto getDishWithCompositions(Long dishId) {
        Dish dish = dishRepository.findById(dishId)
                .orElseThrow(() -> new RuntimeException("Блюдо не найдено: " + dishId));

        // Получаем составы для этого блюда
        List<DishComposition> compositions = compositionRepository.findByDishId(dishId);

        // Устанавливаем составы блюду
        dish.setDishCompositions(compositions);

        // Вызываем toDto с одним параметром
        return dishMapper.toDto(dish);
    }

    public List<DishDto> getDishesByCategory(Long categoryId) {
        List<Dish> dishes = dishRepository.findByCategoryId(categoryId);

        if (dishes.isEmpty()) {
            return List.of();
        }

        List<Long> dishIds = dishes.stream()
                .map(Dish::getId)
                .collect(Collectors.toList());

        List<DishComposition> allCompositions = compositionRepository.findByDishIdIn(dishIds);

        Map<Long, List<DishComposition>> compositionsByDishId = allCompositions.stream()
                .collect(Collectors.groupingBy(DishComposition::getDishId));

        dishes.forEach(dish ->
                dish.setDishCompositions(compositionsByDishId.getOrDefault(dish.getId(), List.of()))
        );

        return dishMapper.toDtoList(dishes);
    }
    public Dish create(Dish dish){
        return dishRepository.save(dish);
    }
    public Dish update(Dish dish){
        Dish currentDish = dishRepository.findById(dish.getId()).orElseThrow(()-> new RuntimeException("Блюдо не найдено"));
        currentDish.setDescription(dish.getDescription());
        currentDish.setAvailable(dish.isAvailable());
        currentDish.setCategoryId(dish.getCategoryId());
        currentDish.setTime(dish.getTime());
        currentDish.setId(dish.getId());
        return dishRepository.save(currentDish);

    }
    public void delete(Long id){
        List<DishComposition> compositions = compositionRepository.findByDishId(id);
        for (int i = 0; i < compositions.size(); i++) {
            compositionRepository.delete(compositions.get(i));
        }
        dishRepository.deleteById(id);
    }
}
