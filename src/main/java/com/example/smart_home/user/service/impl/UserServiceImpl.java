package com.example.smart_home.user.service.impl;

import org.springframework.stereotype.Service;

import com.example.smart_home.shared.security.CurrentActorProvider;
import com.example.smart_home.user.dto.response.UserDetailResponse;
import com.example.smart_home.user.exception.UserNotFoundException;
import com.example.smart_home.user.mapper.UserMapper;
import com.example.smart_home.user.repository.UserRepository;
import com.example.smart_home.user.service.UserService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    private final CurrentActorProvider currentActorProvider;
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserDetailResponse getCurrentUserInfo() {
        String userId = currentActorProvider.requireCurrentActor().userId();
        return userRepository.findById(userId).map(user -> userMapper.toResponse(user, userId))
                .orElseThrow(() -> new UserNotFoundException(userId));
    }

}
