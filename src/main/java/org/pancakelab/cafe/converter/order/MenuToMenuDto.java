package org.pancakelab.cafe.converter.order;

import java.util.List;

import org.pancakelab.cafe.api.dto.IngredientDTO;
import org.pancakelab.cafe.api.dto.MenuDTO;
import org.pancakelab.cafe.api.dto.PancakeDTO;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.order.Ingredient;
import org.pancakelab.cafe.domain.order.Menu;
import org.pancakelab.cafe.domain.order.Pancake;

public class MenuToMenuDto implements Converter<Menu, MenuDTO> {

    private final Converter<Pancake, PancakeDTO> pancakeConverter;
    private final Converter<Ingredient, IngredientDTO> ingredientConverter;

    public MenuToMenuDto(final Converter<Pancake, PancakeDTO> pancakeConverter,
                         final Converter<Ingredient, IngredientDTO> ingredientConverter) {
        this.pancakeConverter = pancakeConverter;
        this.ingredientConverter = ingredientConverter;
    }

    @Override
    public MenuDTO convert(Menu original) {
        final List<PancakeDTO> pancakes = original.getPancakes() == null ? List.of()
                : original.getPancakes().stream().map(pancakeConverter::convert).toList();
        final List<IngredientDTO> ingredients = original.getIngredients() == null ? List.of()
                : original.getIngredients().stream().map(ingredientConverter::convert).toList();
        return new MenuDTO(original.getName(), pancakes, ingredients);
    }
}

