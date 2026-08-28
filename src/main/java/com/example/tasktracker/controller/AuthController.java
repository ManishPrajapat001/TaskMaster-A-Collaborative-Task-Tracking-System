package com.example.tasktracker.controller;
import com.example.tasktracker.dto.Dtos.*; import com.example.tasktracker.entity.User; import com.example.tasktracker.service.*; import jakarta.validation.Valid; import org.springframework.http.ResponseEntity; import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth") public class AuthController{
 private final AuthService auth; private final UserService users; private final com.example.tasktracker.security.JwtService jwt; public AuthController(AuthService a,UserService u,com.example.tasktracker.security.JwtService j){auth=a;users=u;jwt=j;}
 @PostMapping("/register") public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest r){return ResponseEntity.ok(auth.register(r));}
 @PostMapping("/login") public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest r){return ResponseEntity.ok(auth.login(r));}
 @GetMapping("/me") public UserResponse me(Authentication a){return auth.toDto(users.byEmail(a.getName()));}
 @PutMapping("/me") public UserResponse update(Authentication a,@Valid @RequestBody UpdateProfileRequest r){return auth.toDto(users.update(users.byEmail(a.getName()),r.name()));}
 @PostMapping("/logout") public ResponseEntity<Void> logout(jakarta.servlet.http.HttpServletRequest request){String h=request.getHeader("Authorization");if(h!=null&&h.startsWith("Bearer "))jwt.revoke(h.substring(7));return ResponseEntity.noContent().build();}
}
