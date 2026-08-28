package com.example.tasktracker.service;
import com.example.tasktracker.dto.Dtos.*; import com.example.tasktracker.entity.User; import com.example.tasktracker.security.JwtService; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Service;
@Service public class AuthService{
 private final UserService users; private final PasswordEncoder encoder; private final JwtService jwt; public AuthService(UserService u,PasswordEncoder e,JwtService j){users=u;encoder=e;jwt=j;}
 public AuthResponse register(RegisterRequest r){User u=users.register(r.email(),r.password(),r.name());return new AuthResponse(jwt.generate(u.getId(),u.getEmail()),toDto(u));}
 public AuthResponse login(LoginRequest r){User u=users.byEmail(r.email());if(!encoder.matches(r.password(),u.getPasswordHash()))throw new com.example.tasktracker.exception.ApiException(org.springframework.http.HttpStatus.UNAUTHORIZED,"Invalid credentials");return new AuthResponse(jwt.generate(u.getId(),u.getEmail()),toDto(u));}
 public UserResponse toDto(User u){return new UserResponse(u.getId(),u.getEmail(),u.getName(),u.getRole().name());}
}
