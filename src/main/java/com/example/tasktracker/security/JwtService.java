package com.example.tasktracker.security;
import io.jsonwebtoken.*; import io.jsonwebtoken.security.Keys; import org.springframework.beans.factory.annotation.Value; import org.springframework.stereotype.Service; import javax.crypto.SecretKey; import java.nio.charset.StandardCharsets; import java.util.*; import java.util.concurrent.ConcurrentHashMap;
@Service
public class JwtService {
 private final SecretKey key; private final long expirationMs; private final Set<String> revokedTokens=ConcurrentHashMap.newKeySet();
 public JwtService(@Value("${app.jwt.secret}") String secret,@Value("${app.jwt.expiration-ms}") long expirationMs){if(secret.length()<32)throw new IllegalArgumentException("JWT secret must be at least 32 characters");key=Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));this.expirationMs=expirationMs;}
 public String generate(UUID userId,String email){return Jwts.builder().subject(userId.toString()).claim("email",email).issuedAt(new Date()).expiration(new Date(System.currentTimeMillis()+expirationMs)).signWith(key).compact();}
 public UUID parseUserId(String token){return UUID.fromString(Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getSubject());}
 public String parseEmail(String token){return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().get("email",String.class);}
 public void revoke(String token){revokedTokens.add(token);}
 public boolean isValid(String token){if(revokedTokens.contains(token)) return false; try{Jwts.parser().verifyWith(key).build().parseSignedClaims(token);return true;}catch(JwtException|IllegalArgumentException e){return false;}}
}
