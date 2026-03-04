package cl.aracridav.svua.auth.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.aracridav.svua.auth.entity.RefreshToken;
import cl.aracridav.svua.usuario.entity.Usuario;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long>{
    Optional<RefreshToken> findByToken(String token);

    void deleteByUsuario(Usuario usuario);
}
