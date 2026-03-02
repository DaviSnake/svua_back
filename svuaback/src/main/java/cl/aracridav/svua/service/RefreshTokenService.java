package cl.aracridav.svua.service;

import java.time.Instant;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import cl.aracridav.svua.model.RefreshToken;
import cl.aracridav.svua.model.Usuario;
import cl.aracridav.svua.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {
    @Value("${jwt.refresh-expiration}")
    private Long refreshExpiration;

    private final RefreshTokenRepository repository;

    public RefreshToken createRefreshToken(Usuario usuario) {

        RefreshToken refreshToken = RefreshToken.builder()
                .usuario(usuario)
                .token(UUID.randomUUID().toString())
                .expiryDate(Instant.now().plusMillis(refreshExpiration))
                .empresa(usuario.getEmpresa())
                .build();

        return repository.save(refreshToken);
    }

    public RefreshToken verifyExpiration(RefreshToken token) {
        if (token.getExpiryDate().isBefore(Instant.now())) {
            repository.delete(token);
            throw new RuntimeException("Refresh token expirado");
        }
        return token;
    }

     public void deleteToken(RefreshToken token) {
        repository.delete(token);
    }
}
