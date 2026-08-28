package com.example.tasktracker.controller;
import com.example.tasktracker.dto.Dtos.*; import com.example.tasktracker.service.*; import jakarta.validation.Valid; import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/tasks/{taskId}") public class CollaborationController{
 private final CollaborationService collaboration; private final UserService users; private final AttachmentService attachments; public CollaborationController(CollaborationService c,UserService u,AttachmentService a){collaboration=c;users=u;attachments=a;}
 @GetMapping("/comments") public List<CommentResponse> comments(Authentication a,@PathVariable UUID taskId){return collaboration.listComments(users.byEmail(a.getName()),taskId);}
 @PostMapping("/comments") public CommentResponse comment(Authentication a,@PathVariable UUID taskId,@Valid @RequestBody CommentRequest r){return collaboration.addComment(users.byEmail(a.getName()),taskId,r);}
 @GetMapping("/attachments") public List<AttachmentResponse> attachments(Authentication a,@PathVariable UUID taskId){return attachments.list(users.byEmail(a.getName()),taskId);}
 @PostMapping(value="/attachments",consumes=MediaType.MULTIPART_FORM_DATA_VALUE) public AttachmentResponse upload(Authentication a,@PathVariable UUID taskId,@RequestPart("file") org.springframework.web.multipart.MultipartFile file){return attachments.upload(users.byEmail(a.getName()),taskId,file);}
}
