package org.pancakelab.cafe.dao.impl;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import org.pancakelab.cafe.dao.UserDAO;
import org.pancakelab.cafe.domain.user.Role;
import org.pancakelab.cafe.domain.user.User;

/**
 * TODO: Document this class.
 */
public class UserDAOImpl implements UserDAO{

    private final Map<Long, User> userStore = new ConcurrentHashMap<>();
    private final Lock lock = new ReentrantLock();
    {
        userStore.put(1L, new User(1L, "Admin", "admin", "password", Role.ADMIN, true));
    }

    @Override
    public User save(User user) {
        try {
            lock.lock();
            if (user.getId() == null) {
                Long newId = generateUserId();
                user.setId(newId);
            }
            userStore.put(user.getId(), user);
        } finally {
            lock.unlock();
        }
        return user;
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userStore.values().stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst();
    }

    @Override
    public Optional<User> findById(Long id) {
        return Optional.ofNullable(userStore.get(id));
    }

    private Long generateUserId() {
        return userStore.keySet().stream().max(Long::compare).orElse(0L) + 1;
    }
}
