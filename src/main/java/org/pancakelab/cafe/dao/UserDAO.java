package org.pancakelab.cafe.dao;

import java.util.Optional;

import org.pancakelab.cafe.domain.user.User;

/**
 * TODO: Document this class.
 */
public interface UserDAO {

    User save(User user);

    Optional<User> findByUsername(String username);

    Optional<User> findById(Long id);
}
