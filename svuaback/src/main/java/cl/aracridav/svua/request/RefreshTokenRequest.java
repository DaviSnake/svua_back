package cl.aracridav.svua.request;

import lombok.Data;

@Data
public class RefreshTokenRequest {
    private String refreshToken;
}
