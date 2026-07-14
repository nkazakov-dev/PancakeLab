package org.pancakelab.cafe.controller;

import org.pancakelab.cafe.api.ApiResponse;
import org.pancakelab.cafe.api.OrderAPI;
import org.pancakelab.cafe.api.dto.*;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.order.Address;
import org.pancakelab.cafe.domain.order.Ingredient;
import org.pancakelab.cafe.domain.order.Menu;
import org.pancakelab.cafe.domain.order.Order;
import org.pancakelab.cafe.domain.order.Pancake;
import org.pancakelab.cafe.exception.ValidationException;
import org.pancakelab.cafe.logging.Logger;
import org.pancakelab.cafe.logging.LoggerFactory;
import org.pancakelab.cafe.service.OrderService;

public class OrderController implements OrderAPI {

    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    private final OrderService orderService;
    private final Converter<Menu, MenuDTO> menuConverter;
    private final Converter<AddressDTO, Address> addressDTOAddressConverter;
    private final Converter<Order, OrderDTO> orderOrderDTOConverter;
    private final Converter<OrderDTO, Order> orderDTOOrderConverter;
    private final Converter<PancakeDTO, Pancake> pancakeDTOpancakeConverter;
    private final Converter<Pancake, PancakeDTO> pancakePancakeDTOConverter;
    private final Converter<IngredientDTO, Ingredient> ingredientDTOIngredientConverter;

    public OrderController(final OrderService orderService,
                           final Converter<Menu, MenuDTO> menuConverter,
                           final Converter<AddressDTO, Address> addressDTOAddressConverter,
                           final Converter<Order, OrderDTO> orderOrderDTOConverter,
                           final Converter<OrderDTO, Order> orderDTOOrderConverter,
                           final Converter<PancakeDTO, Pancake> pancakeDTOpancakeConverter,
                           final Converter<Pancake, PancakeDTO> pancakePancakeDTOConverter,
                           final Converter<IngredientDTO, Ingredient> ingredientDTOIngredientConverter) {
        this.orderService = orderService;
        this.menuConverter = menuConverter;
        this.addressDTOAddressConverter = addressDTOAddressConverter;
        this.orderOrderDTOConverter = orderOrderDTOConverter;
        this.orderDTOOrderConverter = orderDTOOrderConverter;
        this.pancakeDTOpancakeConverter = pancakeDTOpancakeConverter;
        this.pancakePancakeDTOConverter = pancakePancakeDTOConverter;
        this.ingredientDTOIngredientConverter = ingredientDTOIngredientConverter;
    }

    @Override
    public ApiResponse<MenuDTO> menu() {
        log.info("Get Menu started");
        final Menu menu = orderService.getMenu();
        log.info("Get Menu finished");
        return ApiResponse.of(menuConverter.convert(menu));
    }

    @Override
    public ApiResponse<OrderDTO> create(UserDTO user, AddressDTO address) {
        log.info("Create Order started, params: %s, %s", user, address);
        final Address addressDomain = addressDTOAddressConverter.convert(address);
        final Order order = orderService.create(user.id(), addressDomain);
        log.info("Create Order finished, params: %s, %s", user, address);

        return ApiResponse.of(orderOrderDTOConverter.convert(order));
    }

    @Override
    public ApiResponse<OrderDTO> addPancake(OrderDTO order, PancakeDTO pancake, Integer quantity) {
        log.info("Add Pancake started, params: %s, %s, %s", order, pancake, quantity);
        final Order orderDomain = orderDTOOrderConverter.convert(order);
        final Pancake pancakeDomain = pancakeDTOpancakeConverter.convert(pancake);
        final Order modifiedOrder = orderService.addPancake(orderDomain, pancakeDomain, quantity);
        log.info("Add Pancake finished, params: %s, %s, %s", order, pancake, quantity);

        return ApiResponse.of(orderOrderDTOConverter.convert(modifiedOrder));
    }

    @Override
    public ApiResponse<PancakeDTO> addIngredient(PancakeDTO pancake, IngredientDTO ingredient) {
        log.info("Add Ingredient started, params: %s, %s", pancake, ingredient);
        try {
            final Pancake pancakeDomain = pancakeDTOpancakeConverter.convert(pancake);
            final Ingredient ingredientDomain = ingredientDTOIngredientConverter.convert(ingredient);
            final Pancake modifiedPancake = orderService.addIngredient(pancakeDomain, ingredientDomain);
            log.info("Add Ingredient finished, params: %s, %s", pancake, ingredient);

            return ApiResponse.of(pancakePancakeDTOConverter.convert(modifiedPancake));
        } catch (ValidationException e) {
            log.error("Add Ingredient failed", e);
            return ApiResponse.ofErrorFields(e.getErrorFields());
        }
    }

    @Override
    public ApiResponse<OrderDTO> confirm(OrderDTO order) {
        log.info("Confirm Order started, params: %s", order);
        final Order orderDomain = orderDTOOrderConverter.convert(order);
        final Order confirmedOrderDomain = orderService.confirm(orderDomain);
        log.info("Confirm Order finished, params: %s", order);

        return ApiResponse.of(orderOrderDTOConverter.convert(confirmedOrderDomain));
    }

    @Override
    public ApiResponse<?> cancel(final OrderDTO order) {
        log.info("Cancel Order started, params: %s", order);
        final Order orderDomain = orderDTOOrderConverter.convert(order);
        orderService.cancel(orderDomain);
        log.info("Cancel Order finished, params: %s", order);

        return ApiResponse.success();
    }

    @Override
    public ApiResponse<OrderDTO.StatusDTO> getStatus(OrderDTO order) {
        log.info("Get Status started, params: %s", order);
        final Order orderDomain = orderDTOOrderConverter.convert(order);
        final Order.Status status = orderService.getStatus(orderDomain);
        log.info("Get Status finished, params: %s", order);

        return ApiResponse.of(OrderDTO.StatusDTO.valueOf(status.name()));
    }
}
