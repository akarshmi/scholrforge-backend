package dev.akarshmi.scholrforge.auth.controller;

import dev.akarshmi.scholrforge.auth.constants.AuthConstants;

import dev.akarshmi.scholrforge.auth.dto.LoginRequestDto;
import dev.akarshmi.scholrforge.auth.dto.RegisterRequestDto;
import dev.akarshmi.scholrforge.auth.dto.UserResponseDto;
import dev.akarshmi.scholrforge.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(AuthConstants.AUTH_BASE_URL)
public class AuthController {

    private final AuthService authService;


    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> registerUser(@Valid @RequestBody RegisterRequestDto dto) {
        return ResponseEntity.ok(authService.registerUser(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDto> loginUser(@Valid @RequestBody LoginRequestDto dto) {
        return ResponseEntity.ok(authService.loginUser(dto));
    }

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }

}
