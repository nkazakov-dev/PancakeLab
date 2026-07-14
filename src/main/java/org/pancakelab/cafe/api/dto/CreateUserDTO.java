package org.pancakelab.cafe.api.dto;

public record CreateUserDTO(String name, String username, String password, RoleDTO role){

}
