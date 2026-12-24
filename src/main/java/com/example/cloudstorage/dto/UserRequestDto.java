package com.example.cloudstorage.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class UserRequestDto {

    @NotBlank(message = "Имя пользователя не может быть пустым")
    @Size(min = 2, max = 30, message = "Имя пользователя должно содержать от 2 до 30 символов")
    @Pattern(
            regexp = "^(?=.*[a-zA-Z0-9])[a-zA-Z0-9_]+$",
            message = "Имя пользователя может содержать только латинские буквы, цифры и подчёркивание и должно включать хотя бы одну букву или цифру"
    )
    private String username;

    @NotBlank(message = "Пароль не может быть пустым")
    @Size(min = 2, max = 30, message = "Пароль должен содержать от 2 до 30 символов")
    private String password;
}
