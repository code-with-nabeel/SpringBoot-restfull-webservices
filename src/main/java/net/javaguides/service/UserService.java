package net.javaguides.service;

import net.javaguides.dto.UserDto;
import net.javaguides.entity.User;

import java.util.List;

public interface UserService {

    UserDto createUser(UserDto user);
    UserDto getUserById(Long user);
    List<UserDto> getAllUser();

    UserDto updateUser(UserDto user);
    void deleteUser(Long id);
}
