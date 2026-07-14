package org.pancakelab.cafe.converter.order;

import org.pancakelab.cafe.api.dto.IngredientDTO;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.order.Ingredient;

public class IngredientToIngredientDto implements Converter<Ingredient, IngredientDTO> {

    @Override
    public IngredientDTO convert(Ingredient original) {
        return new IngredientDTO(original.name(), original.getDisplayName());
    }
}

