package com.example.tasktracker.entity;
import jakarta.persistence.*; import lombok.*; import java.time.Instant; import java.util.*;
@Entity @Table(name="project_members", uniqueConstraints=@UniqueConstraint(columnNames={"project_id","user_id"})) @Getter @Setter @NoArgsConstructor
public class ProjectMember {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) private Project project;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) private User user;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private ProjectRole role;
 @Column(nullable=false) private Instant joinedAt=Instant.now();
 public ProjectMember(Project p,User u,ProjectRole r){project=p;user=u;role=r;}
}
