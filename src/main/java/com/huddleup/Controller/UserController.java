package com.huddleup.Controller;

import com.huddleup.Mappers.BookingMapper;
import com.huddleup.Mappers.UserMapper;
import com.huddleup.Model.dtos.CreateBookingResponseDto;
import com.huddleup.Model.dtos.UserDto;
import com.huddleup.Model.entities.User;
import com.huddleup.Service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/users")
public class UserController {
    private final UserMapper userMapper;
    private final UserService userService;

    public UserController(UserMapper userMapper, UserService userService) {
        this.userMapper = userMapper;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> getUsers () {
        List<User> users = userService.findAllUsers();

        return new ResponseEntity<>(users.stream().map(user -> userMapper.toDto(user)).toList(), HttpStatus.OK);
    }
}
