package pt.flaviolima.manager.finance.service.auth;

import org.springframework.stereotype.Service;
import pt.flaviolima.manager.finance.model.RefreshTokenModel;
import pt.flaviolima.manager.finance.model.UserModel;
import pt.flaviolima.manager.finance.repository.RefreshTokenRepository;
import pt.flaviolima.manager.finance.service.user.GenerateAccessTokenResult;
import pt.flaviolima.manager.finance.service.user.JwtService;

import java.security.SecureRandom;
import java.time.Instant;
import java.time.Period;
import java.time.ZoneOffset;
import java.time.temporal.TemporalAmount;
import java.util.Base64;

@Service
public class AuthService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;
    private final SecureRandom secureRandom = new SecureRandom();

    public AuthService(RefreshTokenRepository refreshTokenRepository, JwtService jwtService) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.jwtService = jwtService;
    }


    public RefreshTokenModel createRefreshToken(UserModel userModel) {
        RefreshTokenModel refreshTokenModel = new RefreshTokenModel();
        refreshTokenModel.setToken(generateToken());
        refreshTokenModel.setCreatedAt(Instant.now());
        refreshTokenModel.setUser(userModel);
        refreshTokenModel.setRevoked(false);
        refreshTokenModel.setExpireDate(Instant.now().atZone(ZoneOffset.UTC).plusMonths(4).toInstant());
        refreshTokenRepository.save(refreshTokenModel);

        return refreshTokenModel;
    }

    public GenerateAccessTokenResult getAccessToken(String refreshToken) {
        RefreshTokenModel refreshTokenModel = refreshTokenRepository.findTokenByToken(refreshToken);
        if (refreshTokenModel == null) {
            throw new IllegalStateException("Refresh Token not found");
        }
        if (refreshTokenModel.getRevoked()) {
            throw new IllegalStateException("Refresh Token revoked");
        }
        UserModel userModel = refreshTokenModel.getUser();
        GenerateAccessTokenResult token = jwtService.generateAccessToken(userModel);
        return token;
    }

    public void revokeRefreshToken(String token) {

        RefreshTokenModel refreshToken = refreshTokenRepository.findTokenByToken(token);

        if (refreshToken == null) {
            return;
        }
        refreshToken.setRevoked(true);
        refreshTokenRepository.save(refreshToken);
    }

    private String generateToken() {
        byte[] data = new byte[64];
        secureRandom.nextBytes(data);

        String encoded = Base64.getUrlEncoder().withoutPadding().encodeToString(data);

        return encoded;
    }


}
