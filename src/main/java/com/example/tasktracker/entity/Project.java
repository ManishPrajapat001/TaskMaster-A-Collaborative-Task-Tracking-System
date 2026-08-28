package com.example.tasktracker.entity;
import jakarta.persistence.*; import lombok.*; import java.time.Instant; import java.util.*;
@Entity @Table(name="projects") @Getter @Setter @NoArgsConstructor
public class Project {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @Column(nullable=false,length=120) private String name;
 @Column(length=500) private String description;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) private User owner;
 @Column(nullable=false) private Instant createdAt=Instant.now();
 public Project(String name,String description,User owner){this.name=name;this.description=description;this.owner=owner;}
}
