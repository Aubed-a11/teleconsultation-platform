package com.teleconsult.auth;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.Map;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

@RestController @RequestMapping("/api/auth")

public class AuthController {
  private final UserRepository users;
  private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
  public AuthController(UserRepository users){this.users=users;}

  public record RegisterRequest(@NotBlank String fullName,@Email @NotBlank String email,
      @Size(min=8) String password,@NotBlank String role) {}
  public record LoginRequest(@Email String email,@NotBlank String password) {}

  @PostMapping("/register")
  public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest r) {
    if(users.existsByEmail(r.email())) return ResponseEntity.status(409).body(Map.of("error","Email dÃ©jÃ  utilisÃ©"));
    String role=r.role().toUpperCase();
    if(!java.util.Set.of("PATIENT","MEDECIN","ADMIN").contains(role))
      return ResponseEntity.badRequest().body(Map.of("error","RÃ´le invalide"));
    UserAccount u=users.save(new UserAccount(r.fullName(),r.email(),encoder.encode(r.password()),role));
    return ResponseEntity.status(201).body(Map.of("id",u.getId(),"fullName",u.getFullName(),"email",u.getEmail(),"role",u.getRole()));
  }
  @PostMapping("/login")
  public ResponseEntity<?> login(@Valid @RequestBody LoginRequest r) {
    var u=users.findByEmail(r.email());
    if(u.isEmpty() || !encoder.matches(r.password(),u.get().getPasswordHash()))
      return ResponseEntity.status(401).body(Map.of("error","Identifiants incorrects"));
    // Jeton de dÃ©monstration : Ã  remplacer par un JWT signÃ© et vÃ©rifiÃ© par les services.
    String token=java.util.Base64.getUrlEncoder().withoutPadding()
      .encodeToString((u.get().getId()+":"+u.get().getEmail()+":"+u.get().getRole()).getBytes());
    return ResponseEntity.ok(Map.of("token",token,"user",Map.of("id",u.get().getId(),
      "fullName",u.get().getFullName(),"email",u.get().getEmail(),"role",u.get().getRole())));
  }
}



