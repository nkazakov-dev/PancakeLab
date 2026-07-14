package org.pancakelab.cafe.validator;

import java.util.Map;

import org.pancakelab.cafe.domain.order.Ingredient;
import org.pancakelab.cafe.domain.order.Pancake;
import org.pancakelab.cafe.exception.ValidationException;

/**
 * TODO: Document this class.
 */
public class MilkChocolateValidator extends IngredientValidator {

    @Override
    void validateIngredient(final Pancake pancake) {
        if(pancake.getIngredients().containsKey(Ingredient.DARK_CHOCOLATE)){
            throw new ValidationException(Map.of("pancake", "Pancake cannot add milk chocolate, it already contains dark chocolate"));
        }
    }
}
