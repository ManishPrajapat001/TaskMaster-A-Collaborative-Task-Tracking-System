package com.example.tasktracker.service;
import com.example.tasktracker.dto.Dtos.*; import com.example.tasktracker.entity.*; import com.example.tasktracker.repository.CommentRepository; import org.springframework.stereotype.Service; import java.util.*;
@Service public class CollaborationService{
 private final CommentRepository comments; private final TaskService tasks; private final NotificationService notifications;
 public CollaborationService(CommentRepository c,TaskService t,NotificationService n){comments=c;tasks=t;notifications=n;}
 public CommentResponse addComment(User actor,UUID taskId,CommentRequest r){Task t=tasks.get(actor,taskId);Comment c=comments.save(new Comment(t,actor,r.content()));if(t.getAssignee()!=null&&!t.getAssignee().getId().equals(actor.getId()))notifications.notify(t.getAssignee(),actor.getName()+" commented on task: "+t.getTitle());return response(c);}
 public List<CommentResponse> listComments(User actor,UUID taskId){tasks.get(actor,taskId);return comments.findByTaskIdOrderByCreatedAtAsc(taskId).stream().map(this::response).toList();}
 private CommentResponse response(Comment c){return new CommentResponse(c.getId(),c.getTask().getId(),c.getAuthor().getId(),c.getAuthor().getName(),c.getContent(),c.getCreatedAt());}
}
