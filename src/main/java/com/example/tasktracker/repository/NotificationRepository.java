package com.example.tasktracker.repository;
import com.example.tasktracker.entity.Notification; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface NotificationRepository extends JpaRepository<Notification,UUID>{List<Notification> findTop50ByRecipientIdOrderByCreatedAtDesc(UUID userId);}
