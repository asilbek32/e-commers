package uz.ecommerce.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.temporal.ChronoUnit;


@Component
public class JwtUtil {

    private final JwtEncoder jwtEncoder;
    private final JwtDecoder jwtDecoder;

    @Value("${jwt.expiration}")
    private long expiration;

    public JwtUtil(JwtEncoder jwtEncoder, JwtDecoder jwtDecoder) {
        this.jwtEncoder = jwtEncoder;
        this.jwtDecoder = jwtDecoder;
    }

    //Token yaratish
    public String generateToken(String email, String role) {
        Instant now = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject(email)
                .claim("role", role)
                .issuedAt(now)
                .expiresAt(now.plus(expiration, ChronoUnit.MILLIS))
                .build();

        return jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
    }

    // Tokendan emailni o'qish
    public String extractEmail(String token) {
        return jwtDecoder.decode(token).getSubject();
    }

    // Tokendan rolni o'qish
    public Appendable extractRole(String token) {
        return jwtDecoder.decode(token).getClaim("role");
    }

    // Tokenni tekshirish (valid yoki yo'q)
    public boolean isTokenExpired(String token) {
        try{
            Jwt jwt = jwtDecoder.decode(token);
            return jwt.getExpiresAt() != null && jwt.getExpiresAt().isBefore(Instant.now());
       } catch (Exception e){
            return false;
       }
    }

}
