package org.pancakelab.cafe.converter.user;

import org.pancakelab.cafe.api.dto.CreateUserDTO;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.user.Role;
import org.pancakelab.cafe.domain.user.User;

public class CreateUserDtoToUser implements Converter<CreateUserDTO, User> {

    @Override
    public User convert(CreateUserDTO original) {
        final User user = new User();
        user.setName(original.name());
        user.setUsername(original.username());
        user.setPassword(original.password());
        user.setRole(Role.valueOf(original.role().name()));
        return user;
    }
}
