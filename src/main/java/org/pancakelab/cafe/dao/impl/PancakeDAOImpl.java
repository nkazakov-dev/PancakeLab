package org.pancakelab.cafe.dao.impl;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.pancakelab.cafe.dao.PancakeDAO;
import org.pancakelab.cafe.domain.order.Ingredient;
import org.pancakelab.cafe.domain.order.Pancake;

/**
 * TODO: Document this class.
 */
public class PancakeDAOImpl implements PancakeDAO {

    private final Map<Long, Pancake> pancakeMap = new ConcurrentHashMap<>();

    {
        Pancake pancake = new Pancake();
        pancake.setId(1L);
        pancake.setName("Standard Pancake");
        pancake.setIngredients(Map.of(Ingredient.MILK_CHOCOLATE, 1, Ingredient.HAZELNUTS, 1));
        pancakeMap.put(pancake.getId(), pancake);

        pancake = new Pancake();
        pancake.setId(2L);
        pancake.setName("Simple Pancake");
        pancake.setIngredients(Map.of(Ingredient.DARK_CHOCOLATE, 1));
        pancakeMap.put(pancake.getId(), pancake);
    }

    @Override
    public List<Pancake> getPancakes() {
        return List.copyOf(pancakeMap.values());
    }

    @Override
    public Optional<Pancake> findById(Long id) {
        return Optional.ofNullable(pancakeMap.get(id));
    }
}
