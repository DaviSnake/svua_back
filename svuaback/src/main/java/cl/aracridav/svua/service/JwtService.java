package cl.aracridav.svua.service;

import java.util.Date;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import cl.aracridav.svua.security.UsuarioPrincipal;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    private static final String SECRET_KEY = "ARACRIDAV_SVUA_586E3272357538782F413F4428472B4B6250655368566B597033733676397924";
    private static final Long JWT_TIME_VALIDITY = (long) (1000 * 60 * 20);

    public String generateToken(UserDetails user) {
        return Jwts.builder()
                .setSubject(user.getUsername())
                .claim("role", user.getAuthorities().iterator().next().getAuthority())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + JWT_TIME_VALIDITY)) // 2min
                .signWith(Keys.hmacShaKeyFor(SECRET_KEY.getBytes()), SignatureAlgorithm.HS256)
                .compact();
    }

    public String generateToken(UsuarioPrincipal user) {

        return Jwts.builder()
                .setSubject(String.valueOf(user.getId()))
                .claim("rol",
                        user.getAuthorities()
                                .iterator()
                                .next()
                                .getAuthority()
                                .replace("ROLE_", "")
                )
                .claim("empresaId", user.getEmpresaId())
                .claim("userName", user.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + JWT_TIME_VALIDITY))
                .signWith(Keys.hmacShaKeyFor(SECRET_KEY.getBytes()), SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }

    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY.getBytes())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String extractRol(String token) {
        return getClaims(token).get("rol", String.class);
    }
    
    public Long extractEmpresaId(String token) {
        return getClaims(token).get("empresaId", Long.class);
    }

    public String extractUserName(String token) {
        return getClaims(token).get("userName", String.class);
    }

}
