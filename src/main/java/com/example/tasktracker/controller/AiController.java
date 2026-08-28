package com.example.tasktracker.controller;
import com.example.tasktracker.dto.Dtos.*; import com.example.tasktracker.service.AiService; import jakarta.validation.Valid; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/ai") public class AiController{private final AiService ai;public AiController(AiService a){ai=a;}@PostMapping("/generate") public AiResponse generate(@Valid @RequestBody AiRequest r){return ai.generate(r.input());}}
