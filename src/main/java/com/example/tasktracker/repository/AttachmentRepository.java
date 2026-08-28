package com.example.tasktracker.repository;
import com.example.tasktracker.entity.Attachment; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface AttachmentRepository extends JpaRepository<Attachment,UUID>{List<Attachment> findByTaskIdOrderByCreatedAtDesc(UUID taskId);}
