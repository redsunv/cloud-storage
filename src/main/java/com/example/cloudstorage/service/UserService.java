package com.example.cloudstorage.service;


import com.example.cloudstorage.dto.UserRequestDto;
import com.example.cloudstorage.dto.UserResponseDto;


import java.util.List;


public interface UserService {
    List<UserResponseDto> findAll();

    UserResponseDto findById(Long id);

    UserResponseDto save(UserRequestDto request);

    void delete(Long id);

}
