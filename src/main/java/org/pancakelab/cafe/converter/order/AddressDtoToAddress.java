package org.pancakelab.cafe.converter.order;

import org.pancakelab.cafe.api.dto.AddressDTO;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.order.Address;

public class AddressDtoToAddress implements Converter<AddressDTO, Address> {

    @Override
    public Address convert(AddressDTO original) {
        final Address address = new Address();
        address.setBuilding(original.building());
        address.setRoom(original.room());
        return address;
    }
}

