package pt.flaviolima.manager.finance.service.user;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pt.flaviolima.manager.finance.model.UserModel;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;


@Service
public class JwtService {

    @Value("${jwt.secretKey}")
    private String jwtSecretKey;

    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
    }

    public GenerateAccessTokenResult generateAccessToken(UserModel user) {
        Date expiration = new Date(System.currentTimeMillis() + 1000*60*60*2);
        String token = Jwts
                .builder()
                .subject(String.valueOf(user.getId()))
                .issuedAt(new Date())
                .expiration(expiration)
                .signWith(getSecretKey())
                .compact();
        return new GenerateAccessTokenResult(token, expiration);

    }

    public Long getUserIdFromToken(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return Long.valueOf(claims.getSubject());
    }
}

