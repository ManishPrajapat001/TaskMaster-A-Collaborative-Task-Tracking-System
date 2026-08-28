package com.example.tasktracker.repository;
import com.example.tasktracker.entity.*; import org.springframework.data.domain.*; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import java.util.*;
public interface TaskRepository extends JpaRepository<Task,UUID>{
 @Query("select t from Task t where (:projectId is null or t.project.id=:projectId) and (:assigneeId is null or t.assignee.id=:assigneeId) and (:status is null or t.status=:status) and (:q is null or lower(t.title) like lower(concat('%',:q,'%')) or lower(coalesce(t.description,'')) like lower(concat('%',:q,'%')))")
 Page<Task> search(@Param("projectId") UUID projectId,@Param("assigneeId") UUID assigneeId,@Param("status") TaskStatus status,@Param("q") String q,Pageable pageable);
}
