
package com.furkanacademy.identity.service;

import com.furkanacademy.identity.dto.user.UserCreateRequest;
import com.furkanacademy.identity.dto.user.UserResponse;
import com.furkanacademy.identity.entity.User;
import com.furkanacademy.identity.mapper.UserMapper;
import com.furkanacademy.identity.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

	private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponse create(UserCreateRequest request) {

        String email = request.email().trim().toLowerCase();

        
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email is already in use");
        }

        User user = User.create(
                email,
                passwordEncoder.encode(request.password())
        );

        User savedUser = userRepository.save(user);

        return userMapper.toResponse(savedUser);
    }

    public UserResponse getById(UUID userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found")
                );

        return userMapper.toResponse(user);
    }
}
