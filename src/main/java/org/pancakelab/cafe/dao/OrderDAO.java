package org.pancakelab.cafe.dao;

import java.util.Optional;

import org.pancakelab.cafe.domain.order.Order;
import org.pancakelab.cafe.domain.order.Order.Status;

/**
 * TODO: Document this interface.
 */
public interface OrderDAO {

    Order save(Order order);

    Optional<Order> findById(Long id);

    void delete(Long id);

    Optional<Order> findFirstByStatus(Status status);
}
