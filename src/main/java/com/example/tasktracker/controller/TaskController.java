package com.example.tasktracker.controller;
import com.example.tasktracker.dto.Dtos.*; import com.example.tasktracker.entity.*; import com.example.tasktracker.service.*; import jakarta.validation.Valid; import org.springframework.data.domain.Page; import org.springframework.http.*; import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/tasks") public class TaskController{
 private final TaskService tasks; private final UserService users; public TaskController(TaskService t,UserService u){tasks=t;users=u;}
 @PostMapping public TaskResponse create(Authentication a,@Valid @RequestBody TaskCreateRequest r){return tasks.create(users.byEmail(a.getName()),r);}
 @GetMapping public Page<TaskResponse> search(Authentication a,@RequestParam(required=false) UUID projectId,@RequestParam(required=false) UUID assigneeId,@RequestParam(required=false) TaskStatus status,@RequestParam(required=false) String q,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size,@RequestParam(defaultValue="createdAt") String sort){return tasks.search(users.byEmail(a.getName()),projectId,assigneeId,status,q,page,size,sort);}
 @GetMapping("/{id}") public TaskResponse get(Authentication a,@PathVariable UUID id){return tasks.response(tasks.get(users.byEmail(a.getName()),id));}
 @PutMapping("/{id}") public TaskResponse update(Authentication a,@PathVariable UUID id,@Valid @RequestBody TaskUpdateRequest r){return tasks.update(users.byEmail(a.getName()),id,r);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(Authentication a,@PathVariable UUID id){tasks.delete(users.byEmail(a.getName()),id);return ResponseEntity.noContent().build();}
 @PatchMapping("/{id}/complete") public TaskResponse complete(Authentication a,@PathVariable UUID id){Task t=tasks.get(users.byEmail(a.getName()),id);return tasks.update(users.byEmail(a.getName()),id,new TaskUpdateRequest(t.getTitle(),t.getDescription(),t.getDueDate(),TaskStatus.COMPLETED,t.getAssignee()==null?null:t.getAssignee().getId()));}
}
