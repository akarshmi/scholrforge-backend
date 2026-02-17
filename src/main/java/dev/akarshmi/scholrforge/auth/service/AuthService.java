package dev.akarshmi.scholrforge.auth.service;

import dev.akarshmi.scholrforge.auth.dto.LoginRequestDto;
import dev.akarshmi.scholrforge.auth.dto.RegisterRequestDto;
import dev.akarshmi.scholrforge.auth.dto.UserResponseDto;
import org.springframework.stereotype.Service;

@Service
public interface AuthService {

    UserResponseDto registerUser(RegisterRequestDto registerRequestDto);
    UserResponseDto loginUser(LoginRequestDto loginRequestDto);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
}
