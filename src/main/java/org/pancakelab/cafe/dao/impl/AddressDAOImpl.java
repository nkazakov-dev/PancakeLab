package org.pancakelab.cafe.dao.impl;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import org.pancakelab.cafe.dao.AddressDAO;
import org.pancakelab.cafe.domain.order.Address;

/**
 * TODO: Document this class.
 */
public class AddressDAOImpl implements AddressDAO {

    private final Map<Long, Address> addressStore = new ConcurrentHashMap<>();
    private final Lock lock = new ReentrantLock();

    @Override
    public Address save(Address address) {
        try {
            lock.lock();
            if (address.getId() == null) {
                address.setId(generateAddressId());
            }
            addressStore.put(address.getId(), address);
        } finally {
            lock.unlock();
        }
        return address;
    }

    @Override
    public Optional<Address> findByBuildingAndRoom(Integer building, Integer room) {
        return addressStore.values().stream()
                .filter(address -> Objects.equals(address.getBuilding(), building)
                        && Objects.equals(address.getRoom(), room))
                .findFirst();
    }

    private Long generateAddressId() {
        return addressStore.keySet().stream().max(Long::compare).orElse(0L) + 1;
    }
}

