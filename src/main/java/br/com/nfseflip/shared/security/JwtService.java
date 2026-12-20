package br.com.nfseflip.shared.security;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;

@Service
public class JwtService {

 private final SecretKey key;
 private final long expirationSeconds;
 public JwtService(@Value("${app.security.jwt-secret}") String secret,
                   @Value("${app.security.jwt-expiration-seconds:900}") long expirationSeconds) {
  if (secret.getBytes(StandardCharsets.UTF_8).length < 32)
   throw new IllegalArgumentException("JWT secret precisa ter ao menos 32 bytes");
  this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
  this.expirationSeconds = expirationSeconds;
 }
 public String generate(String subject) {
  Instant now = Instant.now();
  return Jwts.builder().subject(subject).issuedAt(Date.from(now)).expiration(Date.from(now.plusSeconds(expirationSeconds))).signWith(key).compact();
 }
 public String subject(String token) {
  return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getSubject();
 }
}
