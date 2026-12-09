package dev.trackr.security;
import dev.trackr.model.User; import io.jsonwebtoken.*; import io.jsonwebtoken.security.Keys; import java.util.Date; import javax.crypto.SecretKey; import org.springframework.beans.factory.annotation.Value; import org.springframework.stereotype.Service;
@Service public class JwtService {
 private final SecretKey key; private final long expiration;
 public JwtService(@Value("${app.jwt.secret}") String secret,@Value("${app.jwt.expiration-ms}") long expiration){this.key=Keys.hmacShaKeyFor(java.util.Base64.getDecoder().decode(secret));this.expiration=expiration;}
 public String generate(User user){long now=System.currentTimeMillis();return Jwts.builder().subject(user.getEmail()).claim("uid",user.getId()).issuedAt(new Date(now)).expiration(new Date(now+expiration)).signWith(key).compact();}
 public String subject(String token){return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getSubject();}
}
