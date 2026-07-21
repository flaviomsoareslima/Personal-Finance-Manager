package pt.flaviolima.manager.finance.controllers.users.response;

import java.util.Date;

public class GetAccessTokenResponse {

    private String accessToken;
    private Date expireDate;

    public GetAccessTokenResponse(String accessToken, Date expireDate) {
        this.accessToken = accessToken;
        this.expireDate = expireDate;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public Date getExpireDate() {
        return expireDate;
    }

    public void setExpireDate(Date expireDate) {
        this.expireDate = expireDate;
    }
}
