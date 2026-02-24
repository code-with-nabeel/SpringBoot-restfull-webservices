package net.javaguides.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import net.javaguides.dto.UserDto;
import net.javaguides.entity.User;
import net.javaguides.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("api/users")
public class UserController {

    private UserService userService;
    @PostMapping
    public ResponseEntity<UserDto>createUser( @Valid @RequestBody UserDto user){
        UserDto saveUser=userService.createUser(user);
        return new ResponseEntity<>(saveUser,HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<UserDto>getUserById(@PathVariable("id") Long  userId){
      UserDto getUser=  userService.getUserById(userId);
      return new ResponseEntity<>(getUser,HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<UserDto>>getAllUser(){
        List<UserDto> get=userService.getAllUser();
        return  new ResponseEntity<>(get,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto>updateUser( @Valid @RequestBody  UserDto user,
                                             @PathVariable ("id") Long userId){
           user.setId(userId);
           UserDto update=userService.updateUser(user);
           return new ResponseEntity<>(update,HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String>deleteUser(@PathVariable("id") Long id){
        userService.deleteUser(id);
        return new ResponseEntity<>("User successfully delete!",HttpStatus.OK);
    }

}
