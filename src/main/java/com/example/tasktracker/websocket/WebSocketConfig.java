package com.example.tasktracker.websocket;
import org.springframework.context.annotation.Configuration; import org.springframework.messaging.simp.config.MessageBrokerRegistry; import org.springframework.web.socket.config.annotation.*;
@Configuration @EnableWebSocketMessageBroker public class WebSocketConfig implements WebSocketMessageBrokerConfigurer{
 @Override public void configureMessageBroker(MessageBrokerRegistry r){r.enableSimpleBroker("/queue","/topic");r.setUserDestinationPrefix("/user");}
 @Override public void registerStompEndpoints(StompEndpointRegistry r){r.addEndpoint("/ws").setAllowedOriginPatterns("http://localhost:3000","http://localhost:5173");}
}
