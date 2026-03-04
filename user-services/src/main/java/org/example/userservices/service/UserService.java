package org.example.userservices.service;

import org.example.userservices.dto.UserRequestDTO;
import org.example.userservices.dto.UserResponseDTO;

public interface UserService {

    UserResponseDTO createUserUsingWebClient(UserRequestDTO dto);

    UserResponseDTO createUserUsingRestTemplate(UserRequestDTO dto);
}