package com.rushi.taskmanager.auth;

import com.rushi.taskmanager.dto.LoginRequest;
import com.rushi.taskmanager.dto.LoginResponse;
import com.rushi.taskmanager.dto.RegisterRequest;
import com.rushi.taskmanager.dto.RegisterResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public RegisterResponse register(@Valid @RequestBody RegisterRequest request){
        System.out.println("REGISTER ENDPOINT HIT");
        return authService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request){
        System.out.println("Login Endpoint hit!");
        return authService.login(request);
    }
}
