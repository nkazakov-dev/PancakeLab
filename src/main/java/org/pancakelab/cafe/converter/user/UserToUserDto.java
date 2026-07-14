package org.pancakelab.cafe.converter.user;

import org.pancakelab.cafe.api.dto.UserDTO;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.user.User;

public class UserToUserDto implements Converter<User, UserDTO> {

    @Override
    public UserDTO convert(User original) {
        return new UserDTO(original.getId());
    }
}

