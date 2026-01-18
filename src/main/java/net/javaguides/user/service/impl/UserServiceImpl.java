package net.javaguides.user.service.impl;

import net.javaguides.user.dto.UserDto;
import net.javaguides.user.entity.User;
import net.javaguides.user.exceptions.ResourceNotFoundException;
import net.javaguides.user.mapper.UserMapper;
import net.javaguides.user.repository.UserRepository;
import net.javaguides.user.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository ;
    private ModelMapper modelMapper ;

    public UserServiceImpl(UserRepository userRepository ,
                           ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.modelMapper=modelMapper ;
    }


    @Override
    public UserDto addUser(UserDto userDto) {

        User user =modelMapper.map(userDto , User.class) ;
        User saveduser = userRepository.save(user) ;
         UserDto savedUserDto = modelMapper.map(saveduser,UserDto.class) ;

         return savedUserDto ;
    }

    @Override
    public UserDto getUSer(Long id) {
        User user = userRepository.findById(id).
                orElseThrow(() -> new
                        ResourceNotFoundException("User not found with id : " + id)) ;
        return modelMapper.map(user , UserDto.class) ;
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<User> users = userRepository.findAll() ;

        return users.stream().map(
                (User user) -> modelMapper.map(user, UserDto.class))
                .collect(Collectors.toList()) ;
    }

    @Override
    public UserDto updateUser(UserDto userDto, Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException
                                ("User not found with id : " + id)
                );

        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        user.setEmail(userDto.getEmail());

        User updatedUser = userRepository.save(user); // update

        return modelMapper.map(updatedUser, UserDto.class);
    }

    @Override
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(( ()-> new
    ResourceNotFoundException("User not found with id : " + id))) ;

        userRepository.deleteById(id);
    }

}
