package org.pancakelab.cafe.service;

import org.pancakelab.cafe.domain.order.Address;

/**
 * TODO: Document this class.
 */
public interface AddressService {

    Address getOrCreate(Address address);
}

