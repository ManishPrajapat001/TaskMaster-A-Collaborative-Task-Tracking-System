package com.example.tasktracker.controller;
import com.example.tasktracker.dto.Dtos.NotificationResponse; import com.example.tasktracker.service.*; import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/notifications") public class NotificationController{
 private final NotificationService service; private final UserService users; public NotificationController(NotificationService s,UserService u){service=s;users=u;}
 @GetMapping public List<NotificationResponse> list(Authentication a){return service.list(users.byEmail(a.getName()));}
}
