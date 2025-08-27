package com.example.auth_api.service;

import com.example.auth_api.dto.UserDTO;
import com.example.auth_api.exception.EmailAlreadyExists;
import com.example.auth_api.jwt.JwtTokenUtils;
import com.example.auth_api.mapper.UserMapper;
import com.example.auth_api.model.User;
import com.example.auth_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserMapper userMapper;

    private final UserRepository userRepository;

    private final JwtTokenUtils jwtTokenUtils;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public UserDTO registerUser(UserDTO userDTO) {

        userDTO.setPassword(passwordEncoder.encode(userDTO.getPassword()));

        if (userRepository.existsByEmail(userDTO.getEmail())) {
            throw new EmailAlreadyExists("Email already exists");
        }

        final User user = userMapper.toUser(userDTO);

        final UserDTO result = userMapper.toUserDTO(userRepository.save(user));

        log.debug("User registered: {}", result);

        return result;
    }

    public String loginUser(UserDTO userDTO) {

        final Authentication authentication = new UsernamePasswordAuthenticationToken(
                userDTO.getEmail(), userDTO.getPassword()
        );

        authenticationManager.authenticate(authentication);

        log.debug("User authenticated: {}", userDTO);

        return jwtTokenUtils.generateToken(userDTO);
    }

}
