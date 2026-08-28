package com.example.tasktracker.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.UUID;

@Entity @Table(name="users") @Getter @Setter @NoArgsConstructor
public class User {
  @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
  @Column(nullable=false, unique=true, length=120) private String email;
  @Column(nullable=false, length=120) private String passwordHash;
  @Column(nullable=false, length=80) private String name;
  @Enumerated(EnumType.STRING) @Column(nullable=false, length=20) private Role role = Role.USER;
  @Column(nullable=false) private Instant createdAt = Instant.now();
  @Column(nullable=false) private Instant updatedAt = Instant.now();
  public User(String email,String passwordHash,String name){this.email=email;this.passwordHash=passwordHash;this.name=name;}
  @PreUpdate void touch(){updatedAt=Instant.now();}
}
