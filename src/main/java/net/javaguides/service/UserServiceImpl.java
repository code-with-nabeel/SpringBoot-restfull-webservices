package net.javaguides.service;

import lombok.AllArgsConstructor;
import net.javaguides.dto.UserDto;
import net.javaguides.entity.User;
import net.javaguides.exception.ResourceNotFoundException;
import net.javaguides.mapper.userMapper;
import net.javaguides.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService{

    private UserRepository userRepository;

    private ModelMapper modelMapper;

    @Override
    public UserDto createUser(UserDto userDto) {

        //convert userDto into user JPA Entities
        //User user= userMapper.mapToUser(userDto);

        User user=modelMapper.map(userDto,User.class);


        User savedUser=userRepository.save(user);

        // convert user jpa entity to userDto
        //UserDto savedUserDto=userMapper.mapToUserDto(savedUser);

        UserDto savedUserDto=modelMapper.map(savedUser,UserDto.class);

        return savedUserDto;


    }

    @Override
    public UserDto getUserById(Long userId) {
        User user=userRepository.findById(userId).orElseThrow(
                ()-> new ResourceNotFoundException("User","id", userId)
        );
//        return userMapper.mapToUserDto(user);

        return modelMapper.map(user,UserDto.class);
    }

    @Override
    public List<UserDto> getAllUser() {
        List<User> users=userRepository.findAll();
//        return users.stream().map(userMapper::mapToUserDto)
//                .collect(Collectors.toList());

        return users.stream().map((user) -> modelMapper.map(user,UserDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public UserDto updateUser(UserDto user) {
        User existingUser=userRepository.findById(user.getId()).orElseThrow(
                ()->new ResourceNotFoundException("User","id",user.getId()));
        existingUser.setFirstname(user.getFirstname());
        existingUser.setLastname(user.getLastname());
        existingUser.setEmail(user.getEmail());

        User  updateUser=userRepository.save(existingUser);
//        return userMapper.mapToUserDto(updateUser);

        return modelMapper.map(updateUser,UserDto.class);
    }

    @Override
    public void deleteUser(Long id) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User", "id", id));

        userRepository.delete(existingUser);
    }
}
