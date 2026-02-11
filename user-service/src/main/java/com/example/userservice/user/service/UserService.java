package com.example.userservice.user.service;

import com.example.userservice.user.dto.CreateUserRequest;
import com.example.userservice.user.dto.UserResponse;
import com.example.userservice.user.exception.NotFoundException;
import com.example.userservice.user.model.UserEntity;
import com.example.userservice.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    // User Creation
    public UserResponse create(CreateUserRequest request) {
        // Χτίσιμο entity από DTO
        UserEntity user = new UserEntity(request.getEmail(), request.getName());
        UserEntity saved = userRepository.save(user);
        return mapToResponse(saved);
    }

    // Retrieve User
    public UserResponse getById(Long id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + id));
        return mapToResponse(user);
    }

    // (Optional) Retrieve user by email
    public UserResponse getByEmail(String email) {
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found with email: " + email));
        return mapToResponse(user);
    }

    // Mapping entity -> DTO
    private UserResponse mapToResponse(UserEntity user) {
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .name(user.getName())
                .build();
    }
}