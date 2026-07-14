package org.pancakelab.cafe.converter.order;

import java.util.ArrayList;
import java.util.List;

import org.pancakelab.cafe.api.dto.AddressDTO;
import org.pancakelab.cafe.api.dto.OrderDTO;
import org.pancakelab.cafe.api.dto.PancakeDTO;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.order.Address;
import org.pancakelab.cafe.domain.order.Order;
import org.pancakelab.cafe.domain.order.Pancake;

public class OrderDtoToOrder implements Converter<OrderDTO, Order> {

    private final Converter<AddressDTO, Address> addressConverter;
    private final Converter<PancakeDTO, Pancake> pancakeConverter;

    public OrderDtoToOrder(final Converter<AddressDTO, Address> addressConverter,
                           final Converter<PancakeDTO, Pancake> pancakeConverter) {
        this.addressConverter = addressConverter;
        this.pancakeConverter = pancakeConverter;
    }

    @Override
    public Order convert(OrderDTO original) {
        final Order order = new Order();
        order.setId(original.id());
        if (original.address() != null) {
            order.setAddress(addressConverter.convert(original.address()));
        }

        final List<Order.Detail> details = new ArrayList<>();
        if (original.details() != null) {
            original.details().forEach(detailDTO -> {
                final Order.Detail detail = new Order.Detail();
                detail.setPancake(pancakeConverter.convert(detailDTO.pancake()));
                detail.setQuantity(detailDTO.quantity());
                details.add(detail);
            });
        }
        order.setDetails(details);

        if (original.status() != null) {
            order.setStatus(Order.Status.valueOf(original.status().name()));
        }
        return order;
    }
}

