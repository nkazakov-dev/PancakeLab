package org.pancakelab.cafe.api;

import org.pancakelab.cafe.api.dto.CreateUserDTO;
import org.pancakelab.cafe.api.dto.SignInDTO;
import org.pancakelab.cafe.api.dto.UserDTO;

public interface UserAPI {

    ApiResponse<?> create(CreateUserDTO createUser);

    ApiResponse<UserDTO> signIn(SignInDTO signIn);
}
