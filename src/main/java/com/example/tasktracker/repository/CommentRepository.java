package com.example.tasktracker.repository;
import com.example.tasktracker.entity.Comment; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface CommentRepository extends JpaRepository<Comment,UUID>{List<Comment> findByTaskIdOrderByCreatedAtAsc(UUID taskId);}
