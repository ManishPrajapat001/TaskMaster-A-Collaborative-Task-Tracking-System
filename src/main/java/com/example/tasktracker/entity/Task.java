package com.example.tasktracker.entity;
import jakarta.persistence.*; import lombok.*; import java.time.*; import java.util.*;
@Entity @Table(name="tasks", indexes={@Index(name="idx_task_status",columnList="status"),@Index(name="idx_task_due_date",columnList="dueDate")}) @Getter @Setter @NoArgsConstructor
public class Task {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @Column(nullable=false,length=180) private String title;
 @Column(length=5000) private String description;
 private LocalDate dueDate;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private TaskStatus status=TaskStatus.OPEN;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) private Project project;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) private User creator;
 @ManyToOne(fetch=FetchType.LAZY) private User assignee;
 @Column(nullable=false) private Instant createdAt=Instant.now();
 @Column(nullable=false) private Instant updatedAt=Instant.now();
 @PreUpdate void touch(){updatedAt=Instant.now();}
 public Task(String title,String description,LocalDate dueDate,Project p,User c){this.title=title;this.description=description;this.dueDate=dueDate;this.project=p;this.creator=c;}
}
