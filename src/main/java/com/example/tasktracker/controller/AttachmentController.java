package com.example.tasktracker.controller;
import com.example.tasktracker.service.*; import org.springframework.core.io.ByteArrayResource; import org.springframework.http.*; import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/attachments") public class AttachmentController{
 private final AttachmentService service; private final UserService users; public AttachmentController(AttachmentService s,UserService u){service=s;users=u;}
 @GetMapping("/{id}/download") public ResponseEntity<ByteArrayResource> download(Authentication a,@PathVariable UUID id){var d=service.download(users.byEmail(a.getName()),id);return ResponseEntity.ok().contentType(MediaType.parseMediaType(d.contentType())).header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=\""+d.filename().replace("\"","")+"\"").body(new ByteArrayResource(d.bytes()));}
}
