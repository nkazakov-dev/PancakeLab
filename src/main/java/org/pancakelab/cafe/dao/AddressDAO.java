package org.pancakelab.cafe.dao;

import java.util.Optional;

import org.pancakelab.cafe.domain.order.Address;

/**
 * TODO: Document this class.
 */
public interface AddressDAO {

    Address save(Address address);

    Optional<Address> findByBuildingAndRoom(Integer building, Integer room);
}

