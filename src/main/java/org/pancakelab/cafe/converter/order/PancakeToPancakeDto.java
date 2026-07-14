package org.pancakelab.cafe.converter.order;

import org.pancakelab.cafe.api.dto.PancakeDTO;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.order.Pancake;

public class PancakeToPancakeDto implements Converter<Pancake, PancakeDTO> {

    @Override
    public PancakeDTO convert(Pancake original) {
        return new PancakeDTO(original.getId(), original.getName(), original.getDescription(), original.getIngredients());
    }
}

