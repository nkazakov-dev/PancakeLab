package org.pancakelab.cafe.domain.order;

import java.io.Serializable;
import java.util.*;

public class Pancake implements Serializable {
    private Long id;
    private String name;
    private Map<Ingredient, Integer> ingredients;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<Ingredient, Integer> getIngredients() {
        if(ingredients == null){
            ingredients = new HashMap<>();
        }
        return ingredients;
    }

    public List<String> getIngredientsDisplayName() {
        return ingredients.keySet().stream().map(Ingredient::getDisplayName).toList();
    }

    public void setIngredients(Map<Ingredient, Integer> ingredients) {
        this.ingredients = ingredients;
    }

    public String getDescription() {
        return "Delicious pancake with %s!".formatted(String.join(", ", getIngredientsDisplayName()));
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pancake pancake = (Pancake) o;
        return Objects.equals(id, pancake.id) && Objects.equals(name, pancake.name) && Objects.equals(ingredients, pancake.ingredients);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, ingredients);
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", Pancake.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("name='" + name + "'")
                .add("ingredients=" + ingredients)
                .add("description='" + getDescription() + "'")
                .toString();
    }
}
