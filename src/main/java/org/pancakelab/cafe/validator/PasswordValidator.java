package org.pancakelab.cafe.validator;

import org.pancakelab.cafe.exception.ValidationException;

import java.util.Map;
import java.util.Objects;

public class PasswordValidator implements Validator<String>{

    private int minLength = 8;

    private PasswordValidator(){
    }

    private PasswordValidator(int minLength){
        this.minLength = minLength;
    }

    @Override
    public void validate(String password) {
        if(Objects.isNull(password) || password.length() < minLength){
            throw new ValidationException(Map.of("password", "Password length must be at least %d".formatted(minLength)));
        }
    }

    public static PasswordValidator ofDefault(){
        return new PasswordValidator();
    }
}
