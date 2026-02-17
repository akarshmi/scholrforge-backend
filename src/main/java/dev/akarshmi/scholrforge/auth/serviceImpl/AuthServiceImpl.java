package dev.akarshmi.scholrforge.auth.serviceImpl;
import dev.akarshmi.scholrforge.auth.constants.AuthConstants;
import dev.akarshmi.scholrforge.auth.dto.LoginRequestDto;
import dev.akarshmi.scholrforge.auth.dto.RegisterRequestDto;
import dev.akarshmi.scholrforge.auth.dto.UserResponseDto;
import dev.akarshmi.scholrforge.auth.entity.Provider;
import dev.akarshmi.scholrforge.auth.entity.User;
import dev.akarshmi.scholrforge.auth.entity.UserStatus;
import dev.akarshmi.scholrforge.auth.exception.validation.*;
import dev.akarshmi.scholrforge.auth.helper.UserMapperInterface;
import dev.akarshmi.scholrforge.auth.repository.UserRepository;
import dev.akarshmi.scholrforge.auth.service.AuthService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final UserMapperInterface  userMapper;
    private final PasswordEncoder passwordEncoder;




    @Override
    public UserResponseDto registerUser(RegisterRequestDto dto) {
        //validate request dto
        validateRegisterRequestDto(dto);
        // now verify the dto
        verifyRegisterRequestDto(dto);
        //create user
        User user = createUser(dto);
        //save user to db
        User savedUser = userRepository.save(user);
        //map user to user response dto
        UserResponseDto mappedUser = userMapper.toResponseDto(savedUser);
        //return response in responseDto
        return mappedUser;
    }

    @Override
    public UserResponseDto loginUser(LoginRequestDto dto) {
        // validate the login request dto
        validateLoginRequest(dto);
        //verify the login request dto
        verifyLoginRequest(dto);
        //login
        UserResponseDto loggedInUser = login(dto);
        //grant access
        //generate tokens and send
        //jwt token
        //sent the response
        return loggedInUser;
    }


    public UserResponseDto login(LoginRequestDto dto) {
        //extract the user first
        User user = userRepository.findByEmail(dto.email());
        // check password then
        if (passwordEncoder.matches(dto.password(), user.getPasswordHash())) {
            return userMapper.toResponseDto(user);
        }else {
            throw new BadCredentialsException(AuthConstants.INVALID_CREDENTIALS);
        }

    }








    @Override
    public boolean existsByEmail(String email) {
        return false;
    }

    @Override
    public boolean existsByUsername(String username) {
        return false;
    }

    void validateRegisterRequestDto(RegisterRequestDto dto)  {
        if(dto.email().isBlank()){
            throw new InvalidEmailException(AuthConstants.EMAIL_NOT_BLANK);
        }
        if(dto.username().isBlank()) {
            throw new InvalidUsernameException(AuthConstants.USERNAME_NOT_BLANK);
        }
        if (dto.name().isBlank()) {
            throw new InvalidNameException(AuthConstants.NAME_NOT_BLANK);
        }
    }

    void verifyRegisterRequestDto(RegisterRequestDto dto) {
        if (userRepository.existsByEmail(dto.email())){
            throw new EmailAlreadyExistsException(AuthConstants.EMAIL_ALREADY_EXISTS);
        }
        if (userRepository.existsByUsername(dto.username())){
            throw new UsernameAlreadyExistsException(AuthConstants.USERNAME_ALREADY_EXISTS);
        }
    }

    User createUser(RegisterRequestDto dto) {
        User user = User.builder()
                .name(dto.name())
                .username(dto.username())
                .email(dto.email())
                .passwordHash(passwordEncoder.encode(dto.password()))
                .phone(dto.phone())
                .emailVerified(false)
                .provider(Provider.LOCAL)
                .avatarUrl(dto.avtarUrl())
                .status(UserStatus.PENDING)
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
        return user;
    }



    void validateLoginRequest(LoginRequestDto dto) {
        if(dto.email().isBlank()){
            throw new InvalidEmailException(AuthConstants.EMAIL_NOT_BLANK);
        }
        if(dto.password().isBlank()) {
            throw new InvalidUsernameException(AuthConstants.PASSWORD_NOT_BLANK);
        }
    }

    void verifyLoginRequest(LoginRequestDto dto) {
        if (!userRepository.existsByEmail(dto.email())){
            throw new UserDoesNotExistsException(AuthConstants.USER_DOES_NOT_EXISTS);
        }

    }

}