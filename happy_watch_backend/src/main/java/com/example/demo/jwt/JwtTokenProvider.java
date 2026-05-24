package com.example.demo.jwt;

import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.example.demo.model.CustomUserDetail;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.UnsupportedJwtException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class JwtTokenProvider {
    private static final String JWT_SECRET = "leduy2004";


    private final long JWT_EXPIRATION = 604800000L;


    public String generateToken(CustomUserDetail userDetails) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + JWT_EXPIRATION);
        System.out.println(userDetails);
        return Jwts.builder()
                .setHeaderParam("typ","JWT")
                .claim("username",userDetails.getUsername())
                .claim("id",userDetails.getNd().getId())
                .claim("exp",expiryDate)
                .signWith(SignatureAlgorithm.HS256, JWT_SECRET)
                .compact();
    }

    public String loginGenarateToken(CustomUserDetail userDetails) {
        System.out.println(userDetails);
        return Jwts.builder()
                .setHeaderParam("typ","JWT")
                .claim("username",userDetails.getUsername())
                .claim("id",userDetails.getNd().getId())
                .claim("exp",new Date((new Date()).getTime() + 30000000))
                .claim("authorities", userDetails.getAuthorities().stream()
                        .map(GrantedAuthority::getAuthority)
                        .collect(Collectors.toList()))
                .signWith(SignatureAlgorithm.HS256, JWT_SECRET)
                .compact();
    }

    public String getUserIdFromJWT(String token) {
        Claims claims = Jwts.parser()
                .setSigningKey(JWT_SECRET)
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject();
    }

    public boolean validateToken(String authToken) {
        try {
            Jwts.parser().setSigningKey(JWT_SECRET).parseClaimsJws(authToken);
            return true;
        } catch (MalformedJwtException ex) {
            log.error("Invalid JWT token");
        } catch (ExpiredJwtException ex) {
            log.error("Expired JWT token");
        } catch (UnsupportedJwtException ex) {
            log.error("Unsupported JWT token");
        } catch (IllegalArgumentException ex) {
            log.error("JWT claims string is empty.");
        }
        return false;
    }


    public static String getTokenFromRequest() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder
                .getRequestAttributes()).getRequest();

        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }

    public static Map<String, Object> getCurrentTokenInfo() {
        String token = getTokenFromRequest();
        if (token == null) {
            return null;
        }
        return getTokenInfo(token);
    }

    public static Map<String, Object> getTokenInfo(String token) {
        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(JWT_SECRET)
                    .parseClaimsJws(token)
                    .getBody();
            Map<String, Object> tokenInfo = new HashMap<>();
            tokenInfo.put("username", claims.get("username"));
            tokenInfo.put("id", claims.get("id"));
            Object expObj = claims.get("exp");
            if (expObj instanceof Date) {
                Date expirationDate = (Date) expObj;
                tokenInfo.put("expirationDate", expirationDate);
                tokenInfo.put("isExpired", expirationDate.before(new Date()));
            } else if (expObj instanceof Long) {
                Date expirationDate = new Date((Long) expObj);
                tokenInfo.put("expirationDate", expirationDate);
                tokenInfo.put("isExpired", expirationDate.before(new Date()));
            }
            String tokenWithoutSignature = token.substring(0, token.lastIndexOf('.'));
            String[] parts = tokenWithoutSignature.split("\\.");
            String headerJson = new String(Base64.getDecoder().decode(parts[0]));
            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> header = mapper.readValue(headerJson, Map.class);
            tokenInfo.put("type", header.get("typ"));
            claims.forEach((key, value) -> {
                if (!tokenInfo.containsKey(key)) {
                    tokenInfo.put(key, value);
                }
            });

            return tokenInfo;
        } catch (MalformedJwtException ex) {
            throw new RuntimeException("Token không hợp lệ");
        } catch (ExpiredJwtException ex) {
            throw new RuntimeException("Token đã hết hạn");
        } catch (UnsupportedJwtException ex) {
            throw new RuntimeException("Token không được hỗ trợ");
        } catch (IllegalArgumentException ex) {
            throw new RuntimeException("Token claims rỗng");
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi parse token: " + e.getMessage());
        }
    }

    public static Object getClaimFromCurrentToken(String claimName) {
        Map<String, Object> tokenInfo = getCurrentTokenInfo();
        return tokenInfo != null ? tokenInfo.get(claimName) : null;
    }

}
