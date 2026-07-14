package org.pancakelab.cafe.converter.delivery;

import org.pancakelab.cafe.api.dto.AddressDTO;
import org.pancakelab.cafe.api.dto.DeliveryDTO;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.order.Address;
import org.pancakelab.cafe.domain.order.Order;

public class DeliveryDTOToOrder implements Converter<DeliveryDTO, Order> {

    private final Converter<AddressDTO, Address> addressConverter;

    public DeliveryDTOToOrder(final Converter<AddressDTO, Address> addressConverter) {
        this.addressConverter = addressConverter;
    }

    @Override
    public Order convert(final DeliveryDTO original) {
        final Order order = new Order();
        order.setId(original.orderId());
        if (original.address() != null) {
            order.setAddress(addressConverter.convert(original.address()));
        }
        return order;
    }
}

