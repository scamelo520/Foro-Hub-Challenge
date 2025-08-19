package com.foro.hub.api.rest.infra.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.foro.hub.api.rest.user.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.*;
import java.util.Date;

@Service
public class TokenService {

    @Value("${api.security.token.secret}")
    private String secret;

    public String GenerateToken(User user){
        try {
            var algorithm = Algorithm.HMAC256(secret);
            return JWT.create()
                    .withIssuer("API Foro.hub")
                    .withSubject(user.getEmail())
                    //.withClaim("id", user.getIdUser())
                    .withIssuedAt(generateCreationDate())
                    .withExpiresAt(generateExpirationDate())
                    .sign(algorithm);
        } catch (JWTCreationException exception){
            throw new RuntimeException("Error generating JWT token", exception);
        }
    }

    private Instant generateExpirationDate() {
        return LocalDateTime.now(ZoneId.of("GMT-5")).plusHours(2).toInstant(ZoneOffset.of("-05:00"));
    }

    private Instant generateCreationDate(){
        return LocalDateTime.now(ZoneId.of("GMT-5")).toInstant(ZoneOffset.of("-05:00"));
    }

    public String getSubject(String tokenJWT){
        System.out.println("Token JWT received: " +tokenJWT);
        if (tokenJWT == null){
            throw new IllegalArgumentException("JWT token cannot be null");
        }

        try {
            String token = tokenJWT.replace("Bearer ", "");

            Algorithm algorithm = Algorithm.HMAC256(secret);
            JWTVerifier verifier = JWT.require(algorithm)
                    .withIssuer("API Foro.hub")
                    .build();

            System.out.println("Token JWT antes de verificar: " +token);

            DecodedJWT decodedJWT = verifier.verify(token);
            String subject = decodedJWT.getSubject();

            System.out.println("Extracted subject" +subject);

            if (subject == null) {
                throw new JWTVerificationException("JWT token does not contain a subject");
            }

            return subject;

        } catch (JWTVerificationException exception){
            throw new RuntimeException("JWT Token invalid or expired"+exception);
        }
    }
}
