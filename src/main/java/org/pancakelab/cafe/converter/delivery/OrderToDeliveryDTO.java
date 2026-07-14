package org.pancakelab.cafe.converter.delivery;

import org.pancakelab.cafe.api.dto.AddressDTO;
import org.pancakelab.cafe.api.dto.DeliveryDTO;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.order.Address;
import org.pancakelab.cafe.domain.order.Order;

public class OrderToDeliveryDTO implements Converter<Order, DeliveryDTO> {

    private final Converter<Address, AddressDTO> addressConverter;

    public OrderToDeliveryDTO(final Converter<Address, AddressDTO> addressConverter) {
        this.addressConverter = addressConverter;
    }

    @Override
    public DeliveryDTO convert(final Order original) {
        final AddressDTO address = original.getAddress() == null ? null
                : addressConverter.convert(original.getAddress());
        return new DeliveryDTO(original.getId(), address, original.getId());
    }
}

