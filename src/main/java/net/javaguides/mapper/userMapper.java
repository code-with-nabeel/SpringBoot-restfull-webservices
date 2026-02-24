package net.javaguides.mapper;

import net.javaguides.dto.UserDto;
import net.javaguides.entity.User;

public class userMapper {


    //convert user jpa Entity into userdto
    public static UserDto mapToUserDto(User user){
        UserDto userDto=new UserDto(
                user.getId(),
                user.getFirstname(),
                user.getLastname(),
                user.getEmail()
        );
        return userDto;
    }

    //convert userDto into user jpa entity
    public static User mapToUser(UserDto userDto){
        User user=new User(
         userDto.getId(),
        userDto.getFirstname(),
        userDto.getLastname(),
        userDto.getEmail()
        );

        return user;
    }


}
