package com.example.tasktracker.service;
import com.example.tasktracker.dto.Dtos.*; import com.example.tasktracker.entity.*; import com.example.tasktracker.exception.ApiException; import com.example.tasktracker.repository.*; import org.springframework.http.HttpStatus; import org.springframework.stereotype.Service; import java.util.*;
@Service public class ProjectService{
 final ProjectRepository projects; final ProjectMemberRepository members; final UserService users;
 public ProjectService(ProjectRepository p,ProjectMemberRepository m,UserService u){projects=p;members=m;users=u;}
 public Project create(User owner,ProjectCreateRequest r){Project p=projects.save(new Project(r.name(),r.description(),owner));members.save(new ProjectMember(p,owner,ProjectRole.OWNER));return p;}
 public Project get(UUID id){return projects.findById(id).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"Project not found"));}
 public ProjectMember requireMember(UUID projectId,UUID userId){return members.findByProjectIdAndUserId(projectId,userId).orElseThrow(()->new ApiException(HttpStatus.FORBIDDEN,"You are not a member of this project"));}
 public ProjectMember join(User user,UUID projectId){Project p=get(projectId);return members.findByProjectIdAndUserId(projectId,user.getId()).orElseGet(()->members.save(new ProjectMember(p,user,ProjectRole.MEMBER)));}
 public ProjectMember invite(User actor,UUID projectId,String email){Project p=get(projectId);ProjectMember actorM=requireMember(projectId,actor.getId());if(actorM.getRole()!=ProjectRole.OWNER)throw new ApiException(HttpStatus.FORBIDDEN,"Only the project owner can invite members");User invitee=users.byEmail(email);if(members.findByProjectIdAndUserId(projectId,invitee.getId()).isPresent())throw new ApiException(HttpStatus.CONFLICT,"User is already a member");return members.save(new ProjectMember(p,invitee,ProjectRole.MEMBER));}
 public ProjectResponse response(Project p){List<MemberResponse> ms=members.findByProjectId(p.getId()).stream().map(m->new MemberResponse(m.getUser().getId(),m.getUser().getEmail(),m.getUser().getName(),m.getRole().name())).toList();return new ProjectResponse(p.getId(),p.getName(),p.getDescription(),p.getOwner().getId(),ms);}
}
