package org.pancakelab.cafe.converter.order;

import org.pancakelab.cafe.api.dto.IngredientDTO;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.order.Ingredient;

public class IngredientDtoToIngredient implements Converter<IngredientDTO, Ingredient> {

    @Override
    public Ingredient convert(IngredientDTO original) {
        return Ingredient.valueOf(original.name());
    }
}

