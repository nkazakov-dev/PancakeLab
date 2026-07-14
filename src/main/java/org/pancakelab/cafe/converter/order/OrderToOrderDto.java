package org.pancakelab.cafe.converter.order;

import java.util.List;

import org.pancakelab.cafe.api.dto.AddressDTO;
import org.pancakelab.cafe.api.dto.OrderDTO;
import org.pancakelab.cafe.api.dto.PancakeDTO;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.order.Address;
import org.pancakelab.cafe.domain.order.Order;
import org.pancakelab.cafe.domain.order.Pancake;

public class OrderToOrderDto implements Converter<Order, OrderDTO> {

    private final Converter<Address, AddressDTO> addressConverter;
    private final Converter<Pancake, PancakeDTO> pancakeConverter;

    public OrderToOrderDto(final Converter<Address, AddressDTO> addressConverter,
                           final Converter<Pancake, PancakeDTO> pancakeConverter) {
        this.addressConverter = addressConverter;
        this.pancakeConverter = pancakeConverter;
    }

    @Override
    public OrderDTO convert(Order original) {
        final AddressDTO address = original.getAddress() == null ? null
                : addressConverter.convert(original.getAddress());
        final List<OrderDTO.DetailDTO> details = original.getDetails() == null ? List.of()
                : original.getDetails().stream()
                        .map(detail -> new OrderDTO.DetailDTO(
                                pancakeConverter.convert(detail.getPancake()), detail.getQuantity()))
                        .toList();
        final OrderDTO.StatusDTO status = original.getStatus() == null ? null
                : OrderDTO.StatusDTO.valueOf(original.getStatus().name());
        return new OrderDTO(original.getId(), address, details, status);
    }
}

