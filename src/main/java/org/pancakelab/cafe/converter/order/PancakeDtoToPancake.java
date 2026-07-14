package org.pancakelab.cafe.converter.order;

import java.util.LinkedHashMap;

import org.pancakelab.cafe.api.dto.PancakeDTO;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.order.Pancake;

public class PancakeDtoToPancake implements Converter<PancakeDTO, Pancake> {

    @Override
    public Pancake convert(PancakeDTO original) {
        final Pancake pancake = new Pancake();
        pancake.setId(original.id());
        pancake.setName(original.name());
        pancake.setIngredients(original.ingredients() == null ? new LinkedHashMap<>()
                : new LinkedHashMap<>(original.ingredients()));
        return pancake;
    }
}

