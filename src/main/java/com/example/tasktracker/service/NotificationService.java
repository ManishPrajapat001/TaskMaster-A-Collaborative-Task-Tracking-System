package com.example.tasktracker.service;
import com.example.tasktracker.dto.Dtos.NotificationResponse; import com.example.tasktracker.entity.*; import com.example.tasktracker.repository.NotificationRepository; import org.springframework.messaging.simp.SimpMessagingTemplate; import org.springframework.stereotype.Service; import java.util.*;
@Service public class NotificationService{
 private final NotificationRepository repo;  private final SimpMessagingTemplate ws; public NotificationService(NotificationRepository r,SimpMessagingTemplate w){repo=r;ws=w;}
 public void notify(User recipient,String message){Notification n=repo.save(new Notification(recipient,message));ws.convertAndSend("/topic/notifications/"+recipient.getId(),new NotificationResponse(n.getId(),n.getMessage(),n.isReadFlag(),n.getCreatedAt()));}
 public List<NotificationResponse> list(User u){return repo.findTop50ByRecipientIdOrderByCreatedAtDesc(u.getId()).stream().map(n->new NotificationResponse(n.getId(),n.getMessage(),n.isReadFlag(),n.getCreatedAt())).toList();}
}
