package cl.aracridav.svua.auth.service;

import cl.aracridav.svua.auth.entity.RefreshToken;
import cl.aracridav.svua.usuario.entity.Usuario;

public interface RefreshTokenService {

    public RefreshToken createRefreshToken(Usuario usuario);

    public RefreshToken verifyExpiration(RefreshToken token);

    public void deleteToken(RefreshToken token);

}
