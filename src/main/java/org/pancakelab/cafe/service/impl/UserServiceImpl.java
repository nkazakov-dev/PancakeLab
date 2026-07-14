package org.pancakelab.cafe.service.impl;

import java.util.Map;

import org.pancakelab.cafe.dao.UserDAO;
import org.pancakelab.cafe.domain.user.User;
import org.pancakelab.cafe.exception.AuthenticationException;
import org.pancakelab.cafe.exception.ValidationException;
import org.pancakelab.cafe.service.UserService;

/**
 * TODO: Document this class.
 */
public class UserServiceImpl implements UserService {

    private final UserDAO userDAO;

    public UserServiceImpl(final UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    @Override
    public User create(User user) {
        user.setActive(true);
        return userDAO.save(user);
    }

    @Override
    public User signIn(String username, String password) {
        return userDAO.findByUsername(username)
                .filter(User::isActive)
                .filter(user -> user.getPassword().equals(password))
                .orElseThrow(() -> new AuthenticationException("Invalid username or password"));
    }

    @Override
    public User getById(Long id) {
        return userDAO.findById(id)
                .orElseThrow(() -> new ValidationException(Map.of("user", "User not found")));
    }
}
