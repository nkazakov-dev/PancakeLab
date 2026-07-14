package org.pancakelab.cafe.dao.impl;

import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import org.pancakelab.cafe.dao.OrderDAO;
import org.pancakelab.cafe.domain.order.Order;
import org.pancakelab.cafe.domain.order.Order.Status;

/**
 * TODO: Document this class.
 */
public class OrderDAOImpl implements OrderDAO {

    private final Map<Long, Order> orderMap = new ConcurrentHashMap<>();
    private final Lock lock = new ReentrantLock();

    @Override
    public Order save(Order order) {
        try {
            lock.lock();
            if (order.getId() == null) {
                order.setId(generateOrderId());
            }
            orderMap.put(order.getId(), order);
        } finally {
            lock.unlock();
        }
        return order;
    }

    @Override
    public Optional<Order> findById(Long id) {
        return Optional.ofNullable(orderMap.get(id));
    }

    @Override
    public void delete(Long id) {
        try {
            lock.lock();
            orderMap.remove(id);
        } finally {
            lock.unlock();
        }
    }

    @Override
    public Optional<Order> findFirstByStatus(final Status status) {
        return orderMap.values().stream()
                .filter(order -> order.getStatus() == status)
                .min(Comparator.comparing(Order::getUpdatedTimestamp));
    }

    private Long generateOrderId() {
        return orderMap.keySet().stream().max(Long::compare).orElse(0L) + 1;
    }
}
