package com.example.cloudstorage.entity;

import jakarta.persistence.*;
import lombok.Getter;



@Getter
@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 50)
    private String username;
    @Column(nullable = false, length = 255)
    private String password;

    protected UserEntity() {
    }

    public UserEntity(String username, String password) {
        this.username = username;
        this.password = password;
    }

    @Override
    public String toString() {
        return String.format("User[id=%d, username='%s']", id, username);
    }
}
