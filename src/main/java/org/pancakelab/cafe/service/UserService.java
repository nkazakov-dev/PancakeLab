package org.pancakelab.cafe.service;

import org.pancakelab.cafe.domain.user.User;

/**
 * TODO: Document this class.
 */
public interface UserService {

    User create(User user);

    User signIn(String username, String password);

    User getById(Long id);
}
