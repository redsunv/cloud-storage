package com.example.cloudstorage.service.impl;

import com.example.cloudstorage.entity.UserEntity;
import com.example.cloudstorage.exception.UserAlreadyExistsException;
import com.example.cloudstorage.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public void registerUser(String username, String rawPassword) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new UserAlreadyExistsException(username);
        }
        String encodedPassword = passwordEncoder.encode(rawPassword);
        userRepository.save(new UserEntity(username, encodedPassword));
    }
}
