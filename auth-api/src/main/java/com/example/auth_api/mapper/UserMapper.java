package com.example.auth_api.mapper;

import com.example.auth_api.dto.UserDTO;
import com.example.auth_api.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toUser(UserDTO userDTO) {
        return new User(userDTO.getId(), userDTO.getEmail(), userDTO.getPassword());
    }

    public UserDTO toUserDTO(User user) {
        return new UserDTO(user.getId(), user.getEmail(), user.getPassword());
    }

}
