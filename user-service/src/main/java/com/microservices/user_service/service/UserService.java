package com.microservices.user_service.service;

import com.microservices.user_service.dto.RegisterRequest;
import com.microservices.user_service.dto.UserResponse;
import com.microservices.user_service.entity.User;
import com.microservices.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


/**
 * @author RashikTimalsina
 * @created 31/03/2026
 */

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    //
    public UserResponse registerUser(RegisterRequest request) {
        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email is already in use");
        }

        //register/create the new  user
        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword())
                .role(User.Role.USER).
                build();

        //save the user to the database
        User saved = userRepository.save(user);
        return mapToResponse(saved);
    }


    public List<UserResponse> getAllUsers() {
       return userRepository.findAll()
               .stream()
               .map(this::mapToResponse)
               .collect(Collectors.toList());
    }


    public UserResponse getUserById(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + id));
        return mapToResponse(user);
    }


    private UserResponse mapToResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole().name())
                .createdAt(user.getCreatedAt())
                .build();
    }

}
