package com.example.tasktracker.entity;
import jakarta.persistence.*; import lombok.*; import java.time.Instant; import java.util.*;
@Entity @Table(name="notifications") @Getter @Setter @NoArgsConstructor
public class Notification {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) private User recipient;
 @Column(nullable=false,length=1000) private String message;
 @Column(nullable=false) private boolean readFlag=false;
 @Column(nullable=false) private Instant createdAt=Instant.now();
 public Notification(User r,String m){recipient=r;message=m;}
}
