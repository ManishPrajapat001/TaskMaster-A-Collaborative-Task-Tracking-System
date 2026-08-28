package com.example.tasktracker.service;
import com.example.tasktracker.entity.User; import com.example.tasktracker.exception.ApiException; import com.example.tasktracker.repository.UserRepository; import org.springframework.http.HttpStatus; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Service; import java.util.*;
@Service public class UserService{
 private final UserRepository repo; private final PasswordEncoder encoder; public UserService(UserRepository r,PasswordEncoder e){repo=r;encoder=e;}
 public User register(String email,String password,String name){email=email.trim().toLowerCase();if(repo.findByEmailIgnoreCase(email).isPresent())throw new ApiException(HttpStatus.CONFLICT,"Email already registered");return repo.save(new User(email,encoder.encode(password),name.trim()));}
 public User byEmail(String email){return repo.findByEmailIgnoreCase(email).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"User not found"));}
 public User byId(UUID id){return repo.findById(id).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"User not found"));}
 public User update(User u,String name){u.setName(name.trim());return repo.save(u);}
}
