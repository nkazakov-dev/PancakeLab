package org.pancakelab.cafe.service;

import java.util.Optional;

import org.pancakelab.cafe.domain.order.Address;
import org.pancakelab.cafe.domain.order.Ingredient;
import org.pancakelab.cafe.domain.order.Menu;
import org.pancakelab.cafe.domain.order.Order;
import org.pancakelab.cafe.domain.order.Order.Status;
import org.pancakelab.cafe.domain.order.Pancake;

/**
 * TODO: Document this interface.
 */
public interface OrderService {

    Menu getMenu();

    Order create(Long userId, Address address);

    Order addPancake(Order order, Pancake pancake, Integer quantity);

    Pancake addIngredient(Pancake pancake, Ingredient ingredient);

    Order confirm(Order order);

    void cancel(Order order);

    Order.Status getStatus(Order order);

    Optional<Order> nextOrder(Status status);

    Order startCooking(Order order);

    Order completeCooking(Order order);

    Order startDelivery(Order order);

    Order completeDelivery(Order order);
}
