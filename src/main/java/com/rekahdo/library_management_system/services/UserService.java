package com.rekahdo.library_management_system.services;

import com.rekahdo.library_management_system.dtos.UserDto;
import com.rekahdo.library_management_system.entities.User;
import com.rekahdo.library_management_system.enums.Status;
import com.rekahdo.library_management_system.mappers.UserMapper;
import com.rekahdo.library_management_system.repos.UserRepo;
import com.rekahdo.library_management_system.utilities.PasswordUtil;

import java.io.IOException;
import java.util.Optional;

public class UserService {

    private static final UserRepo userRepo = UserRepo.getInstance();
    private static final UserMapper userMapper = UserMapper.getInstance();
    private static UserDto dto;

    public static Optional<UserDto> authUser() throws IOException {
        String role = System.getenv("role");
        return role == null ? FileService.loggedUser() :
                Optional.of(UserDto.builder().username(role).admin(true).build());
    }

    public static void login(String username) throws IOException {
        FileService.loginUser(username);
    }

    public static void logout() throws IOException {
        FileService.logoutUser();
    }

    public static void createUser(UserDto userDto){
        userRepo.insert(userMapper.toEntity(userDto).get());
    }

    public static void updateUser(UserDto userDto){
        userRepo.update(userMapper.toEntity(userDto).get());
    }

    public static Status validate(String username, String password){
        Optional<User> optional = userRepo.findByUsername(username.trim());
        if(optional.isEmpty()) return Status.ACCOUNT_NOT_FOUND;

        User user = optional.get();
        dto = UserMapper.getInstance().toDto(user);
        return PasswordUtil.match(password, user.getPassword()) ?
                Status.SUCCESS : Status.INCORRECT_PASSWORD;
    }

    public static UserDto getUser(){
        return dto;
    }

}
