package com.example.tasktracker.entity;
import jakarta.persistence.*; import lombok.*; import java.time.Instant; import java.util.*;
@Entity @Table(name="comments") @Getter @Setter @NoArgsConstructor
public class Comment {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) private Task task;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) private User author;
 @Column(nullable=false,length=5000) private String content;
 @Column(nullable=false) private Instant createdAt=Instant.now();
 public Comment(Task t,User a,String c){task=t;author=a;content=c;}
}
