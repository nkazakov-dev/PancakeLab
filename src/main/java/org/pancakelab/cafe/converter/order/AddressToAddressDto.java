package org.pancakelab.cafe.converter.order;

import org.pancakelab.cafe.api.dto.AddressDTO;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.order.Address;

public class AddressToAddressDto implements Converter<Address, AddressDTO> {

    @Override
    public AddressDTO convert(Address original) {
        return new AddressDTO(original.getBuilding(), original.getRoom());
    }
}

