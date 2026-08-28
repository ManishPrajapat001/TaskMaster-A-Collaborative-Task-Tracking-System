package com.example.tasktracker.repository;
import com.example.tasktracker.entity.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface ProjectMemberRepository extends JpaRepository<ProjectMember,UUID>{Optional<ProjectMember> findByProjectIdAndUserId(UUID p,UUID u); List<ProjectMember> findByProjectId(UUID p);}
