package org.pancakelab.cafe.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.pancakelab.cafe.dao.MenuDAO;
import org.pancakelab.cafe.dao.OrderDAO;
import org.pancakelab.cafe.domain.order.Address;
import org.pancakelab.cafe.domain.order.Ingredient;
import org.pancakelab.cafe.domain.order.Menu;
import org.pancakelab.cafe.domain.order.Order;
import org.pancakelab.cafe.domain.order.Order.Status;
import org.pancakelab.cafe.domain.order.Pancake;
import org.pancakelab.cafe.domain.user.User;
import org.pancakelab.cafe.exception.ValidationException;
import org.pancakelab.cafe.service.AddressService;
import org.pancakelab.cafe.service.OrderService;
import org.pancakelab.cafe.service.UserService;
import org.pancakelab.cafe.validator.DarkChocolateValidator;
import org.pancakelab.cafe.validator.HazelnutsValidator;
import org.pancakelab.cafe.validator.IngredientValidator;
import org.pancakelab.cafe.validator.MilkChocolateValidator;
import org.pancakelab.cafe.validator.WhippedCreamValidator;

/**
 * TODO: Document this class.
 */
public class OrderServiceImpl implements OrderService {

    private final OrderDAO orderDAO;
    private final MenuDAO menuDAO;
    private final UserService userService;
    private final AddressService addressService;
    private final Map<Ingredient, IngredientValidator> ingredientValidators;

    {
        ingredientValidators = new HashMap<>();
        ingredientValidators.put(Ingredient.MILK_CHOCOLATE, new MilkChocolateValidator());
        ingredientValidators.put(Ingredient.DARK_CHOCOLATE, new DarkChocolateValidator());
        ingredientValidators.put(Ingredient.WHIPPED_CREAM, new WhippedCreamValidator());
        ingredientValidators.put(Ingredient.HAZELNUTS, new HazelnutsValidator());

    }

    public OrderServiceImpl(final OrderDAO orderDAO,
                            final MenuDAO menuDAO,
                            final UserService userService,
                            final AddressService addressService) {
        this.orderDAO = orderDAO;
        this.menuDAO = menuDAO;
        this.userService = userService;
        this.addressService = addressService;
    }

    @Override
    public Menu getMenu() {
        return menuDAO.getMenu();
    }

    @Override
    public Order create(Long userId, Address address) {
        final User user = userService.getById(userId);
        final Address persistedAddress = addressService.getOrCreate(address);

        final Order order = new Order();
        order.setUser(user);
        order.setAddress(persistedAddress);
        order.setDetails(new ArrayList<>());
        order.setStatus(Order.Status.DRAFT);
        order.setCreatedTimestamp(LocalDateTime.now());
        order.setUpdatedTimestamp(LocalDateTime.now());

        return orderDAO.save(order);
    }

    @Override
    public Order addPancake(Order order, Pancake pancake, Integer quantity) {
        final Order existingOrder = getOrder(order);

        final Order.Detail detail = new Order.Detail();
        detail.setPancake(pancake);
        detail.setQuantity(quantity);

        existingOrder.getDetails().add(detail);
        existingOrder.setUpdatedTimestamp(LocalDateTime.now());

        return orderDAO.save(existingOrder);
    }

    @Override
    public Pancake addIngredient(final Pancake pancake, final Ingredient ingredient) {
        final IngredientValidator validator = ingredientValidators.get(ingredient);
        if (validator != null) {
            validator.validate(pancake);
        }
        pancake.getIngredients().compute(ingredient, (key, value) -> value == null ? 1 : value + 1);
        return pancake;
    }

    @Override
    public Order confirm(Order order) {
        return changeStatus(order, Order.Status.CONFIRMED);
    }

    @Override
    public void cancel(Order order) {
        final Order existingOrder = getOrder(order);
        orderDAO.delete(existingOrder.getId());
    }

    @Override
    public Order.Status getStatus(Order order) {
        return getOrder(order).getStatus();
    }

    @Override
    public Optional<Order> nextOrder(final Status status) {
        return orderDAO.findFirstByStatus(status);
    }

    @Override
    public Order startCooking(Order order) {
        return changeStatus(order, Order.Status.COOKING);
    }

    @Override
    public Order completeCooking(Order order) {
        return changeStatus(order, Order.Status.READY);
    }

    @Override
    public Order startDelivery(Order order) {
        return changeStatus(order, Order.Status.DELIVERING);
    }

    @Override
    public Order completeDelivery(Order order) {
        return changeStatus(order, Order.Status.COMPLETED);
    }

    private Order changeStatus(Order order, Order.Status newStatus) {
        final Order existingOrder = getOrder(order);
        validateStatusChange(existingOrder.getStatus(), newStatus);
        existingOrder.setStatus(newStatus);
        existingOrder.setUpdatedTimestamp(LocalDateTime.now());

        return orderDAO.save(existingOrder);
    }

    private void validateStatusChange(Order.Status current, Order.Status target) {
        if (current == null || target.ordinal() != current.ordinal() + 1) {
            throw new ValidationException(Map.of("status",
                    "Cannot change order status from %s to %s".formatted(current, target)));
        }
    }

    private Order getOrder(Order order) {
        return orderDAO.findById(order.getId())
                .orElseThrow(() -> new ValidationException(Map.of("order", "Order not found")));
    }
}

