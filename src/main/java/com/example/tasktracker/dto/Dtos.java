package com.example.tasktracker.dto;

import com.example.tasktracker.entity.TaskStatus;
import jakarta.validation.constraints.*;
import java.time.*; import java.util.*;

public final class Dtos {
 private Dtos() {}
 public record RegisterRequest(@Email @NotBlank String email,@NotBlank @Size(min=8,max=120) String password,@NotBlank @Size(max=80) String name){}
 public record LoginRequest(@Email @NotBlank String email,@NotBlank String password){}
 public record AuthResponse(String token,UserResponse user){}
 public record UserResponse(UUID id,String email,String name,String role){ }
 public record UpdateProfileRequest(@NotBlank @Size(max=80) String name){ }
 public record ProjectCreateRequest(@NotBlank @Size(max=120) String name,@Size(max=500) String description){}
 public record InviteRequest(@Email @NotBlank String email){}
 public record MemberResponse(UUID userId,String email,String name,String role){}
 public record ProjectResponse(UUID id,String name,String description,UUID ownerId,List<MemberResponse> members){}
 public record TaskCreateRequest(@NotBlank @Size(max=180) String title,@Size(max=5000) String description,LocalDate dueDate,@NotNull UUID projectId,UUID assigneeId){}
 public record TaskUpdateRequest(@NotBlank @Size(max=180) String title,@Size(max=5000) String description,LocalDate dueDate,@NotNull TaskStatus status,UUID assigneeId){}
 public record TaskResponse(UUID id,String title,String description,LocalDate dueDate,TaskStatus status,UUID projectId,UUID creatorId,UUID assigneeId,Instant createdAt,Instant updatedAt){}
 public record CommentRequest(@NotBlank @Size(max=5000) String content){}
 public record CommentResponse(UUID id,UUID taskId,UUID authorId,String authorName,String content,Instant createdAt){}
 public record AttachmentResponse(UUID id,UUID taskId,String filename,String contentType,long size,Instant createdAt,String downloadUrl){}
 public record NotificationResponse(UUID id,String message,boolean read,Instant createdAt){}
 public record AiRequest(@NotBlank @Size(max=2000) String input){}
 public record AiResponse(String generatedText){}
}
