package ra.edu.ptit_cntt2_it211_session20_ex2.security.jwt;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;
import ra.edu.ptit_cntt2_it211_session20_ex2.security.principal.CustomUserDetails;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;

@Component
@Slf4j
public class JWTProvider {
    @Value("${jwt-secret}") private String jwtSecret;
    @Value("${jwt-expired}") private Long jwtExpired;

    public String generateToken(CustomUserDetails userDetails) {
        Date today = new Date();
        Date expireJWT = new Date(today.getTime() + jwtExpired);
        SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));

        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        return Jwts.builder()
                .subject(userDetails.getUsername())
                .claim("roles", roles)
                .issuedAt(today)
                .expiration(expireJWT)
                .signWith(key)
                .compact();
    }

    public boolean validateToken(String token) {
        try {
            SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
            Jwts.parser().verifyWith(key).build().parseSignedClaims(token);
            return true;
        } catch (UnsupportedJwtException e) {
            log.info("Hệ thống không hỗ trợ jwt");
            throw new RuntimeException("Hệ thống không hỗ trợ jwt", e);
        }catch (ExpiredJwtException e){
            log.info("Chuỗi jwt hết hạn");
            throw new RuntimeException("Chuỗi jwt hết hạn", e);
        }catch (MalformedJwtException e){
            log.info("Chuỗi jwt sai định dạng");
            throw new RuntimeException("Chuỗi jwt sai định dạng", e);
        }catch (SignatureException e){
            log.info("Sai chữ kí JWT");
            throw new RuntimeException("Sai chữ kí JWT", e);
        }catch (IllegalArgumentException e){
            log.info("Chuỗi JWT rỗng");
            throw new RuntimeException("Chuỗi JWT rỗng", e);
        }catch (JwtException e){
            log.info("Lỗi xác thực JWT");
            throw new RuntimeException("Lỗi xác thực JWT", e);
        }
    }

    public String getUsernameFromToken(String token) {
        SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getSubject();
    }
}
