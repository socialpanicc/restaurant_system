package com.system.rest.entities.dto;// DishMapper.java

import com.system.rest.dto.DishCompositionDto;
import com.system.rest.entities.Dish;
import com.system.rest.entities.DishComposition;
import com.system.rest.entities.Ingredient;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class DishMapper {

    public DishDto toDto(Dish dish) {
        if (dish == null) {
            return null;
        }

        List<DishCompositionDto> compositionDtos = mapCompositions(dish.getDishCompositions());

        return new DishDto(
                dish.getId(),
                dish.getDescription(),
                dish.isAvailable(),
                dish.getCategory() != null ? dish.getCategory().getDescription() : null,
                dish.getCategory().getId(),
                dish.getTime(),
                compositionDtos,
                dish.getPrice()
        );
    }

    public List<DishDto> toDtoList(List<Dish> dishes) {
        if (dishes == null) {
            return Collections.emptyList();
        }
        return dishes.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private List<DishCompositionDto> mapCompositions(List<DishComposition> compositions) {
        if (compositions == null) {
            return Collections.emptyList();
        }

        return compositions.stream()
                .map(this::mapComposition)
                .collect(Collectors.toList());
    }

    private DishCompositionDto mapComposition(DishComposition composition) {
        if (composition == null) {
            return null;
        }

        Ingredient ingredient = composition.getIngredient();
        double unitPrice = ingredient != null ? ingredient.getUnitPrice() : 0.0;
        String unit = ingredient != null ? ingredient.getUnit() : "";
        String ingredientName = ingredient != null ? ingredient.getDescription() : "";

        return new DishCompositionDto(
                composition.getId(),
                composition.getIngredientId(),
                ingredientName,
                composition.getQuantity(),
                unit,
                unitPrice,
                composition.getQuantity() * unitPrice
        );
    }
}