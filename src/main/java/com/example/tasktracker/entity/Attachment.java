package com.example.tasktracker.entity;
import jakarta.persistence.*; import lombok.*; import java.time.Instant; import java.util.*;
@Entity @Table(name="attachments") @Getter @Setter @NoArgsConstructor
public class Attachment {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) private Task task;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) private User uploader;
 @Column(nullable=false,length=255) private String originalFilename;
 @Column(nullable=false,length=500) private String storagePath;
 @Column(nullable=false,length=150) private String contentType;
 @Column(nullable=false) private long size;
 @Column(nullable=false) private Instant createdAt=Instant.now();
 public Attachment(Task t,User u,String f,String p,String ct,long s){task=t;uploader=u;originalFilename=f;storagePath=p;contentType=ct;size=s;}
}
