package com.example.cloudstorage.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.TestPropertySource;

import static org.assertj.core.api.Assertions.assertThat;
@TestPropertySource("classpath:application-test.properties")
@SpringBootTest
public class ConfigTest {

    @Autowired
    PasswordEncoder passwordEncoder;

    @Test
    void  passwordHash_isNotEqualToPassword(){
        String password = "password1234";
        String hash = passwordEncoder.encode(password);
        assertThat(hash).isNotEqualTo(password);
    }

    @Test
    void encode_shouldProduceDifferentHashesForSamePassword() {
        String password = "password1234";
        String hash = passwordEncoder.encode(password);
        String hash1 = passwordEncoder.encode(password);
        assertThat(hash).isNotEqualTo(hash1);
    }

}
