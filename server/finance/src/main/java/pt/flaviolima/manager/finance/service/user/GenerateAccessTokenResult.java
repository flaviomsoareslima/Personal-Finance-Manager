package pt.flaviolima.manager.finance.service.user;

import java.util.Date;

public class GenerateAccessTokenResult {
    
    private final String token;
    private final Date expiration;


    public GenerateAccessTokenResult(String token, Date expiration) {
        this.token = token;
        this.expiration = expiration;
    }

    public String getToken() {
        return token;
    }

    public Date getExpiration() {
        return expiration;
    }
}
