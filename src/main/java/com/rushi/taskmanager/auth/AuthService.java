package com.rushi.taskmanager.auth;

import com.rushi.taskmanager.dto.LoginRequest;
import com.rushi.taskmanager.dto.LoginResponse;
import com.rushi.taskmanager.dto.RegisterRequest;
import com.rushi.taskmanager.dto.RegisterResponse;
import com.rushi.taskmanager.security.JwtService;
import com.rushi.taskmanager.user.Role;
import com.rushi.taskmanager.user.UserEntity;
import com.rushi.taskmanager.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtService jwtService;

    public RegisterResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.email())) {
            throw new RuntimeException("Already Exists");
        }
        String encodedPassword = passwordEncoder.encode(request.password());
        UserEntity user = UserEntity.builder()
                .name(request.name())
                .email(request.email())
                .password(encodedPassword)
                .role(Role.USER)
                .build();
        userRepository.save(user);

        return new RegisterResponse("User Registered Successfully", request.email());
    }

    public LoginResponse login(LoginRequest request){
        UserEntity user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("User Not Found"));
        if(!passwordEncoder.matches(request.password(), user.getPassword())){
            throw new RuntimeException("Incorrect Password!");
        }
        String token = jwtService.generateToken(user);

        return new LoginResponse(token, user.getEmail());
    }
}
