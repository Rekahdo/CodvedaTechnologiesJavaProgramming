package com.rekahdo.library_management_system.mappers;

import com.rekahdo.library_management_system.dtos.UserDto;
import com.rekahdo.library_management_system.entities.User;
import com.rekahdo.library_management_system.repos.UserRepo;
import com.rekahdo.library_management_system.utilities.PasswordUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public final class UserMapper implements Mapper<User, UserDto> {

    private static UserMapper instance;

    private UserMapper(){}

    public static UserMapper getInstance() {
        if(instance == null) instance = new UserMapper();
        return instance;
    }

    @Override
    public UserDto toDto(User entity){
        return UserDto.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .createdAt(entity.getCreatedAt())
                .admin(entity.getId() == 1).build();
    }

    @Override
    public Optional<User> toEntity(UserDto dto){
        if(dto == null) return Optional.empty();

        return Optional.of(User.builder()
                .id(dto.getId())
                .username(dto.getUsername())
                .password(dto.getPassword())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .createdAt(dto.getCreatedAt()).build());
    }

    @Override
    public Optional<User> toEntity(ResultSet rs) throws SQLException {
        return Optional.of(User.builder()
                .id(rs.getInt(UserRepo.Column.ID.getValue()))
                .username(rs.getString(UserRepo.Column.USERNAME.getValue()))
                .password(rs.getString(UserRepo.Column.PASSWORD.getValue()))
                .email(rs.getString(UserRepo.Column.EMAIL.getValue()))
                .phone(rs.getString(UserRepo.Column.PHONE.getValue()))
                .createdAt(rs.getObject(UserRepo.Column.CREATED_AT.getValue(), LocalDateTime.class)).build());
    }

    @Override
    public User updateEntity(User source, User target) {
        target.setUsername(source.getUsername() == null ? target.getUsername() : source.getUsername());
        target.setPassword(source.getPassword() == null ? target.getPassword() : source.getPassword());
        target.setEmail(source.getEmail() == null ? target.getEmail() : source.getEmail());
        target.setPhone(source.getPhone() == null ? target.getPhone() : source.getPhone());
        return target;
    }

    @Override
    public User updateEntity(User source, Optional<User> target) {
        if(target.isEmpty()) {
            source.setId(0);
            return source;
        }
        return updateEntity(source, target.get());
    }

    @Override
    public List<UserDto> toDtos(List<User> users){
        return users.stream().map(UserMapper.instance::toDto).toList();
    }

    @Override
    public List<User> toEntities(ResultSet rs) throws SQLException {
        List<User> users = new ArrayList<>();
        while (rs.next()) users.add(toEntity(rs).orElse(null));

        return users;
    }

}
