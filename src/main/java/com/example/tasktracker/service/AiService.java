package com.example.tasktracker.service;
import com.example.tasktracker.dto.Dtos.AiResponse; import org.springframework.beans.factory.annotation.Value; import org.springframework.stereotype.Service; import org.springframework.web.client.RestClient; import java.util.*;
@Service public class AiService{
 private final boolean enabled; private final String endpoint; private final String model; private final RestClient client=RestClient.create();
 public AiService(@Value("${app.ai.enabled}")boolean e,@Value("${app.ai.endpoint}")String ep,@Value("${app.ai.model}")String m){enabled=e;endpoint=ep;model=m;}
 public AiResponse generate(String input){if(!enabled)return new AiResponse("AI generation is disabled. Set AI_ENABLED=true and configure AI_ENDPOINT.");Map<String,Object> body=Map.of("model",model,"prompt","Generate a concise task description or summary from this input:\n"+input,"stream",false);Map<?,?> r=client.post().uri(endpoint).body(body).retrieve().body(Map.class);Object response=r==null?null:r.get("response");return new AiResponse(response==null?"No AI response":""+response);}
}
