package com.example.auth_api.controller;

import com.example.auth_api.dto.UserDTO;
import com.example.auth_api.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @PreAuthorize("permitAll()")
    public ResponseEntity<?> registerUser(@RequestBody UserDTO userDTO) {
        log.info("User registration attempt for: {}", userDTO.getEmail());

        final UserDTO result = authService.registerUser(userDTO);

        log.info("User was registered: {}", userDTO.getEmail());

        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    @PreAuthorize("permitAll()")
    public Map<String, String> loginUser(@RequestBody UserDTO userDTO) {
        log.info("User authorization attempt for: {}", userDTO.getEmail());

        final String result = authService.loginUser(userDTO);

        log.info("User was authorized: {}", userDTO.getEmail());

        return Map.of("Token", result);
    }

}
