package com.luis.cursospringboot.portfolio.myportfoliobackend.mapper;

import com.luis.cursospringboot.portfolio.myportfoliobackend.dto.UserDto;
import com.luis.cursospringboot.portfolio.myportfoliobackend.model.User;

public class UserMapper {
    public static UserDto toDto(User user){
        UserDto userDto = new UserDto();
        userDto.setUsername(user.getUsername());
        return userDto;
    }

    public static User toEntity(UserDto userDto){
        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setPassword(userDto.getPassword());
        return user;
    }
}
