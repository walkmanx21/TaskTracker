package org.walkmanx21.tasktrackerbackend.services;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.walkmanx21.tasktrackerbackend.dto.UserRequestDto;
import org.walkmanx21.tasktrackerbackend.mappers.UserMapper;
import org.walkmanx21.tasktrackerbackend.models.User;
import org.walkmanx21.tasktrackerbackend.repositories.UserRepository;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final UserRepository userRepository;

    public void register(UserRequestDto userRequestDto) {
        User user = userMapper.convertToUser(userRequestDto);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        System.out.println();
    }
}
