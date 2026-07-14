package org.pancakelab.cafe.api.dto;

import java.util.Map;

import org.pancakelab.cafe.domain.order.Ingredient;

public record PancakeDTO(Long id, String name, String description, Map<Ingredient, Integer> ingredients) {
}
