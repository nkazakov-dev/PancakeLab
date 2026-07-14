package org.pancakelab.cafe.controller;

import java.util.Optional;

import org.pancakelab.cafe.api.ApiResponse;
import org.pancakelab.cafe.api.ChefAPI;
import org.pancakelab.cafe.api.dto.CookOrderDTO;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.order.Order;
import org.pancakelab.cafe.domain.order.Order.Status;
import org.pancakelab.cafe.logging.Logger;
import org.pancakelab.cafe.logging.LoggerFactory;
import org.pancakelab.cafe.service.OrderService;

public class ChefController implements ChefAPI {

    private static final Logger log = LoggerFactory.getLogger(ChefController.class);

    private final OrderService orderService;
    private final Converter<Order, CookOrderDTO> orderCookOrderDTOConverter;
    private final Converter<CookOrderDTO, Order> cookOrderDTOOrderConverter;

    public ChefController(final OrderService orderService,
                          final Converter<Order, CookOrderDTO> orderCookOrderDTOConverter,
                          final Converter<CookOrderDTO, Order> cookOrderDTOOrderConverter) {
        this.orderService = orderService;
        this.orderCookOrderDTOConverter = orderCookOrderDTOConverter;
        this.cookOrderDTOOrderConverter = cookOrderDTOOrderConverter;
    }

    @Override
    public ApiResponse<CookOrderDTO> nextOrder() {
        log.info("Next Order started");
        final Optional<Order> order = orderService.nextOrder(Status.CONFIRMED);
        log.info("Next Order finished");

        return ApiResponse.of(order.map(orderCookOrderDTOConverter::convert).orElse(null));
    }

    @Override
    public ApiResponse<?> start(CookOrderDTO cookOrder) {
        log.info("Start Cooking started, params: %s", cookOrder);
        final Order order = cookOrderDTOOrderConverter.convert(cookOrder);
        final Order modified = orderService.startCooking(order);
        log.info("Start Cooking finished, params: %s", cookOrder);

        return ApiResponse.of(orderCookOrderDTOConverter.convert(modified));
    }

    @Override
    public ApiResponse<?> complete(CookOrderDTO cookOrder) {
        log.info("Complete Cooking started, params: %s", cookOrder);
        final Order order = cookOrderDTOOrderConverter.convert(cookOrder);
        final Order modified = orderService.completeCooking(order);
        log.info("Complete Cooking finished, params: %s", cookOrder);

        return ApiResponse.of(orderCookOrderDTOConverter.convert(modified));
    }
}
