package com.example.cloudstorage.controller;


import com.example.cloudstorage.exception.GlobalExceptionHandler;
import com.example.cloudstorage.exception.UserAlreadyExistsException;
import com.example.cloudstorage.service.impl.UserServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;


import static org.mockito.Mockito.doThrow;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class AuthControllerTest {
    @Test
    public void register_whenValidRequest_shouldReturn201WithUsername() throws Exception {
        UserServiceImpl service = Mockito.mock(UserServiceImpl.class);

        AuthController controller = new AuthController(service);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();


        mockMvc.perform(post("/auth/sign-up")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"Infarkt_Miokardovich\",\"password\":\"1234\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.username").value("Infarkt_Miokardovich"));


        Mockito.verify(service).registerUser("Infarkt_Miokardovich", "1234");


    }

    @Test
    public void notRegister_whenUsersConflict_shouldReturn409() throws Exception {
        UserServiceImpl service = Mockito.mock(UserServiceImpl.class);
        doThrow(new UserAlreadyExistsException("Infarkt_Miokardovich"))
                .when(service).registerUser("Infarkt_Miokardovich", "1234");

        AuthController controller = new AuthController(service);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();

        mockMvc.perform(post("/auth/sign-up")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"Infarkt_Miokardovich\",\"password\":\"1234\"}"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").value("Username already taken: Infarkt_Miokardovich"));

        Mockito.verify(service).registerUser("Infarkt_Miokardovich", "1234");


    }

    @Test
    public void notRegister_whenUsersNotValid_shouldReturn400() throws Exception {
        UserServiceImpl service = Mockito.mock(UserServiceImpl.class);

        AuthController controller = new AuthController(service);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();

        mockMvc.perform(post("/auth/sign-up")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"e\",\"password\":\"1234\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message")
                        .value(
                                org.hamcrest.Matchers.containsString("username")));

        Mockito.verifyNoInteractions(service);


    }
    @Test
    public void notRegister_whenPasswordNotValid_shouldReturn400() throws Exception {
        UserServiceImpl service = Mockito.mock(UserServiceImpl.class);

        AuthController controller = new AuthController(service);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();

        mockMvc.perform(post("/auth/sign-up")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"Nest\",\"password\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message")
                        .value(
                                org.hamcrest.Matchers.containsString("password")));

        Mockito.verifyNoInteractions(service);


    }

    @Test
    public void notRegister_whenPasswordAndUserNameNotValid_shouldReturn400() throws Exception {
        UserServiceImpl service = Mockito.mock(UserServiceImpl.class);

        AuthController controller = new AuthController(service);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();

        mockMvc.perform(post("/auth/sign-up")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"//\",\"password\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").
                        value(
                                org.hamcrest.Matchers.containsString("password")));

        Mockito.verifyNoInteractions(service);


    }
    @Test
    void notRegister_whenUsernameBlank_shouldReturn400() throws Exception {
        UserServiceImpl service = Mockito.mock(UserServiceImpl.class);
        AuthController controller = new AuthController(service);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();

        mockMvc.perform(post("/auth/sign-up")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"\",\"password\":\"1234\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value(
                        org.hamcrest.Matchers.containsString("username")));

        Mockito.verifyNoInteractions(service);
    }
    @Test
    void notRegister_whenUsernameIsTooLong_shouldReturn400() throws Exception {
        UserServiceImpl service = Mockito.mock(UserServiceImpl.class);
        AuthController controller = new AuthController(service);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();

        mockMvc.perform(post("/auth/sign-up")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"kvl;difms,foocnfhgyjcnshyfjsmmsshcvdsknvksdnbsnvksbbb\",\"password\":\"1234\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value(
                        org.hamcrest.Matchers.containsString("username")));

        Mockito.verifyNoInteractions(service);
    }

}
