package com.example.cloudstorage.controller;

import com.example.cloudstorage.dto.RegisteredUserResponse;
import com.example.cloudstorage.dto.UserRequestDto;
import com.example.cloudstorage.service.impl.UserServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/auth")
@RestController
public class AuthController {

    private final UserServiceImpl userService;

    public AuthController(UserServiceImpl userService) {
        this.userService = userService;
    }


    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/sign-up")
        public RegisteredUserResponse registerUser(@Valid @RequestBody UserRequestDto requestDto) {
        userService.registerUser(requestDto.getUsername(),requestDto.getPassword());
            return new RegisteredUserResponse(requestDto.getUsername());
        }
    }

