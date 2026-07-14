package org.pancakelab.cafe.dao.impl;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.pancakelab.cafe.dao.MenuDAO;
import org.pancakelab.cafe.dao.PancakeDAO;
import org.pancakelab.cafe.domain.order.Ingredient;
import org.pancakelab.cafe.domain.order.Menu;

/**
 * TODO: Document this class.
 */
public class MenuDAOImpl implements MenuDAO {
    private static final Long DEFAULT_MENU_ID = 1L;

    private final Map<Long, Menu> menuMap = new ConcurrentHashMap<>();

    public MenuDAOImpl(final PancakeDAO pancakeDAO) {
        Menu menu = new Menu();
        menu.setId(DEFAULT_MENU_ID);
        menu.setName("Pancake menu");
        menu.setPancakes(pancakeDAO.getPancakes());
        menu.setIngredients(List.of(Ingredient.values()));
        menuMap.put(menu.getId(), menu);
    }

    @Override
    public Menu getMenu() {
        return menuMap.get(DEFAULT_MENU_ID);
    }
}
