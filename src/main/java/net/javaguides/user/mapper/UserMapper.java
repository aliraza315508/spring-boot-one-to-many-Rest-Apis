package net.javaguides.user.mapper;

import net.javaguides.user.dto.UserDto;
import net.javaguides.user.entity.User;

public class UserMapper {

   public static User mapToUser(UserDto userDto){
        User user = new User() ;
        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        user.setEmail(userDto.getEmail());

        return user ;
    }

     public static UserDto mapToUserDto(User user){
        UserDto userDto = new UserDto() ;
        userDto.setId(user.getId());
        userDto.setFirstName(user.getFirstName());
        userDto.setLastName(user.getLastName());
        userDto.setEmail(user.getEmail());

        return userDto ;
    }
}
