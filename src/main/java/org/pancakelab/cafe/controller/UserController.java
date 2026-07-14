package org.pancakelab.cafe.controller;

import org.pancakelab.cafe.api.ApiResponse;
import org.pancakelab.cafe.api.UserAPI;
import org.pancakelab.cafe.api.dto.CreateUserDTO;
import org.pancakelab.cafe.api.dto.SignInDTO;
import org.pancakelab.cafe.api.dto.UserDTO;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.user.User;
import org.pancakelab.cafe.exception.AuthenticationException;
import org.pancakelab.cafe.exception.Error;
import org.pancakelab.cafe.exception.ValidationException;
import org.pancakelab.cafe.logging.Logger;
import org.pancakelab.cafe.logging.LoggerFactory;
import org.pancakelab.cafe.service.UserService;
import org.pancakelab.cafe.validator.PasswordValidator;

public class UserController implements UserAPI {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;
    private final Converter<CreateUserDTO, User> createUserDTOUserConverter;
    private final Converter<User, UserDTO> userUserDTOConverter;

    public UserController(final UserService userService,
                          final Converter<CreateUserDTO, User> createUserDTOUserConverter,
                          final Converter<User, UserDTO> userUserDTOConverter) {
        this.userService = userService;
        this.createUserDTOUserConverter = createUserDTOUserConverter;
        this.userUserDTOConverter = userUserDTOConverter;
    }

    @Override
    public ApiResponse<?> create(CreateUserDTO createUser) {
        log.info("Create User started, params: %s", createUser);
        try {
            PasswordValidator.ofDefault().validate(createUser.password());
            final User user = createUserDTOUserConverter.convert(createUser);
            userService.create(user);
            log.info("Create User finished, params: %s", createUser);

            return ApiResponse.success();
        } catch (ValidationException e){
            log.error("Create User failed", e);
            return ApiResponse.ofErrorFields(e.getErrorFields());
        }
    }

    @Override
    public ApiResponse<UserDTO> signIn(SignInDTO signIn) {
        log.info("Sign In started, params: %s", signIn);
        try {
            final User user = userService.signIn(signIn.username(), signIn.password());
            log.info("Sign In finished, params: %s", signIn);

            return ApiResponse.of(userUserDTOConverter.convert(user));
        } catch (AuthenticationException e) {
            log.error("Sign In failed", e);
            return ApiResponse.ofError(Error.AUTHENTICATION);
        }
    }
}
