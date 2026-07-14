package org.pancakelab.cafe.service.impl;

import org.pancakelab.cafe.dao.AddressDAO;
import org.pancakelab.cafe.domain.order.Address;
import org.pancakelab.cafe.service.AddressService;

/**
 * TODO: Document this class.
 */
public class AddressServiceImpl implements AddressService {

    private final AddressDAO addressDAO;

    public AddressServiceImpl(final AddressDAO addressDAO) {
        this.addressDAO = addressDAO;
    }

    @Override
    public Address getOrCreate(Address address) {
        return addressDAO.findByBuildingAndRoom(address.getBuilding(), address.getRoom())
                .orElseGet(() -> addressDAO.save(address));
    }
}

