package br.com.nfseflip.modules.auth.api;
import br.com.nfseflip.modules.user.repository.UserRepository;
import br.com.nfseflip.shared.security.JwtService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/api/v1/auth")
public class AuthController {
 private final UserRepository users;
 private final PasswordEncoder encoder;
 private final JwtService jwt;

 public AuthController(UserRepository users,PasswordEncoder encoder,JwtService jwt){
  this.users=users;
  this.encoder=encoder;
  this.jwt=jwt;
 }
 public record LoginRequest(
         @Email
         @NotBlank
         String email,
         @NotBlank
         String password){

 }
 @PostMapping("/login")
 public ResponseEntity<?> login(@RequestBody @Valid LoginRequest req){
  var user=users.findByEmailIgnoreCase(req.email()).orElse(null);
  if(user==null || !user.isActive() || !encoder.matches(req.password(),user.getPasswordHash()))
   return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error","Credenciais inválidas"));
  return ResponseEntity.ok(Map.of("accessToken",jwt.generate(user.getEmail()),"tokenType","Bearer"));
 }
}
