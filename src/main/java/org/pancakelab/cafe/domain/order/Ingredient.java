package org.pancakelab.cafe.domain.order;

import java.io.Serializable;

public enum Ingredient implements Serializable {
    MILK_CHOCOLATE("Milk chocolate"),
    HAZELNUTS("Hazelnuts"),
    DARK_CHOCOLATE("Dark chocolate"),
    WHIPPED_CREAM("Whipped cream");

    private final String displayName;

    Ingredient(String displayName){
        this.displayName = displayName;
    }

    public String getDisplayName(){
        return displayName;
    }
}
