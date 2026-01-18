package net.javaguides.user.service;


import net.javaguides.user.dto.UserDto;

import java.util.List;

public interface UserService {


    UserDto addUser(UserDto userDto) ;

    UserDto getUSer(Long id) ;

    List<UserDto> getAllUsers() ;

    UserDto updateUser(UserDto userDto , Long id) ;

    void deleteUser(Long id) ;
}
