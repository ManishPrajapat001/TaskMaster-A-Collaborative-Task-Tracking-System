package com.example.tasktracker.security;
import com.example.tasktracker.repository.UserRepository; import org.springframework.security.core.userdetails.*; import org.springframework.stereotype.Service;
@Service
public class CustomUserDetailsService implements UserDetailsService {
 private final UserRepository repo; public CustomUserDetailsService(UserRepository repo){this.repo=repo;}
 @Override public UserDetails loadUserByUsername(String email)throws UsernameNotFoundException{return repo.findByEmailIgnoreCase(email).map(u->User.withUsername(u.getEmail()).password(u.getPasswordHash()).roles(u.getRole().name()).build()).orElseThrow(()->new UsernameNotFoundException("User not found"));}
}
