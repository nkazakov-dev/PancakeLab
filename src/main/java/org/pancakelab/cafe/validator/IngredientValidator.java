package org.pancakelab.cafe.validator;

import java.util.Map;

import org.pancakelab.cafe.domain.order.Pancake;
import org.pancakelab.cafe.exception.ValidationException;

/**
 * TODO: Document this class.
 */
public abstract class IngredientValidator implements Validator<Pancake> {

    @Override
    public void validate(final Pancake pancake) {
        if (pancake == null) {
            throw new ValidationException(Map.of("pancake", "Pancake cannot be null"));
        }

        validateIngredient(pancake);
    }

    abstract void validateIngredient(final Pancake pancake);
}
