package dev.trackr.api;

import dev.trackr.model.User; import dev.trackr.repo.UserRepository; import dev.trackr.security.JwtService;
import jakarta.validation.Valid; import jakarta.validation.constraints.*; import java.util.Map;
import org.springframework.http.*; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository users; private final PasswordEncoder passwords; private final JwtService jwt;
 public AuthController(UserRepository users,PasswordEncoder passwords,JwtService jwt){this.users=users;this.passwords=passwords;this.jwt=jwt;}
 public record Register(@NotBlank @Size(max=100) String name,@Email @NotBlank String email,@Size(min=8,max=72) String password){}
 public record Login(@Email @NotBlank String email,@NotBlank @Size(min=8,max=72) String password){}
 @PostMapping("/register") public ResponseEntity<?> register(@Valid @RequestBody Register body){if(users.findByEmail(body.email().toLowerCase()).isPresent())return ResponseEntity.status(409).body(Map.of("message","An account with this email already exists"));User u=users.save(new User(body.name().trim(),body.email().trim(),passwords.encode(body.password())));return ResponseEntity.status(201).body(Map.of("token",jwt.generate(u),"user",Map.of("name",u.getName(),"email",u.getEmail())));}
 @PostMapping("/login") public ResponseEntity<?> login(@Valid @RequestBody Login body){var u=users.findByEmail(body.email().trim().toLowerCase()).orElse(null);if(u==null||!passwords.matches(body.password(),u.getPassword()))return ResponseEntity.status(401).body(Map.of("message","Email or password is incorrect"));return ResponseEntity.ok(Map.of("token",jwt.generate(u),"user",Map.of("name",u.getName(),"email",u.getEmail())));}
}
