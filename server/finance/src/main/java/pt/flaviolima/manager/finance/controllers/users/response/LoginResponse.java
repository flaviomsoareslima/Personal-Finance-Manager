package pt.flaviolima.manager.finance.controllers.users.response;

import java.time.Instant;

public class LoginResponse {

    private String refreshToken;
    private String accessToken;
    private Instant refreshExpireAt;
    private Instant accessExpireAt;

    public LoginResponse() {
    }

    public LoginResponse(String refreshToken, String accessToken, Instant refreshExpireAt, Instant accessExpireAt) {
        this.refreshToken = refreshToken;
        this.accessToken = accessToken;
        this.refreshExpireAt = refreshExpireAt;
        this.accessExpireAt = accessExpireAt;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public Instant getRefreshExpireAt() {
        return refreshExpireAt;
    }

    public void setRefreshExpireAt(Instant refreshExpireAt) {
        this.refreshExpireAt = refreshExpireAt;
    }

    public Instant getAccessExpireAt() {
        return accessExpireAt;
    }

    public void setAccessExpireAt(Instant accessExpireAt) {
        this.accessExpireAt = accessExpireAt;
    }
}
