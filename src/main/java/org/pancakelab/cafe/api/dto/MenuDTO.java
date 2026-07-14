package org.pancakelab.cafe.api.dto;

import java.util.List;

public record MenuDTO(String name, List<PancakeDTO> pancakes, List<IngredientDTO> ingredients) {
}
