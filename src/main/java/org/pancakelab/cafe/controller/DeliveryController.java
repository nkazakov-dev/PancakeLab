package org.pancakelab.cafe.controller;

import java.util.Optional;

import org.pancakelab.cafe.api.ApiResponse;
import org.pancakelab.cafe.api.DeliveryAPI;
import org.pancakelab.cafe.api.dto.DeliveryDTO;
import org.pancakelab.cafe.api.dto.UserDTO;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.order.Order;
import org.pancakelab.cafe.domain.order.Order.Status;
import org.pancakelab.cafe.logging.Logger;
import org.pancakelab.cafe.logging.LoggerFactory;
import org.pancakelab.cafe.service.OrderService;

public class DeliveryController implements DeliveryAPI {

    private static final Logger log = LoggerFactory.getLogger(DeliveryController.class);

    private final OrderService orderService;
    private final Converter<Order, DeliveryDTO> orderDeliveryDTOConverter;
    private final Converter<DeliveryDTO, Order> deliveryDTOOrderConverter;

    public DeliveryController(final OrderService orderService,
                              final Converter<Order, DeliveryDTO> orderDeliveryDTOConverter,
                              final Converter<DeliveryDTO, Order> deliveryDTOOrderConverter) {
        this.orderService = orderService;
        this.orderDeliveryDTOConverter = orderDeliveryDTOConverter;
        this.deliveryDTOOrderConverter = deliveryDTOOrderConverter;
    }

    @Override
    public ApiResponse<DeliveryDTO> nextDelivery(UserDTO courier) {
        log.info("Next Delivery started, params: %s", courier);
        final Optional<Order> order = orderService.nextOrder(Status.READY);
        log.info("Next Delivery finished, params: %s", courier);

        return ApiResponse.of(order.map(orderDeliveryDTOConverter::convert).orElse(null));
    }

    @Override
    public ApiResponse<?> start(DeliveryDTO delivery) {
        log.info("Start Delivery started, params: %s", delivery);
        final Order order = deliveryDTOOrderConverter.convert(delivery);
        final Order modified = orderService.startDelivery(order);
        log.info("Start Delivery finished, params: %s", delivery);

        return ApiResponse.of(orderDeliveryDTOConverter.convert(modified));
    }

    @Override
    public ApiResponse<?> complete(DeliveryDTO delivery) {
        log.info("Complete Delivery started, params: %s", delivery);
        final Order order = deliveryDTOOrderConverter.convert(delivery);
        final Order modified = orderService.completeDelivery(order);
        log.info("Complete Delivery finished, params: %s", delivery);

        return ApiResponse.of(orderDeliveryDTOConverter.convert(modified));
    }
}
