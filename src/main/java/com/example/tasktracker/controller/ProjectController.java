package com.example.tasktracker.controller;
import com.example.tasktracker.dto.Dtos.*; import com.example.tasktracker.entity.*; import com.example.tasktracker.service.*; import jakarta.validation.Valid; import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/projects") public class ProjectController{
 private final ProjectService projects; private final UserService users; public ProjectController(ProjectService p,UserService u){projects=p;users=u;}
 @PostMapping public ProjectResponse create(Authentication a,@Valid @RequestBody ProjectCreateRequest r){return projects.response(projects.create(users.byEmail(a.getName()),r));}
 @GetMapping("/{id}") public ProjectResponse get(Authentication a,@PathVariable UUID id){User u=users.byEmail(a.getName());projects.requireMember(id,u.getId());return projects.response(projects.get(id));}
 @PostMapping("/{id}/invite") public MemberResponse invite(Authentication a,@PathVariable UUID id,@Valid @RequestBody InviteRequest r){ProjectMember m=projects.invite(users.byEmail(a.getName()),id,r.email());return new MemberResponse(m.getUser().getId(),m.getUser().getEmail(),m.getUser().getName(),m.getRole().name());}
 @PostMapping("/{id}/join") public MemberResponse join(Authentication a,@PathVariable UUID id){User u=users.byEmail(a.getName());var m=projects.join(u,id);return new MemberResponse(u.getId(),u.getEmail(),u.getName(),m.getRole().name());}
}
