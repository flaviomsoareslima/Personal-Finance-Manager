package pt.flaviolima.manager.finance.controllers.users;

import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import pt.flaviolima.manager.finance.controllers.users.request.LoginUserRequest;
import pt.flaviolima.manager.finance.controllers.users.request.RegisterUserRequest;
import pt.flaviolima.manager.finance.controllers.users.response.GetAccessTokenResponse;
import pt.flaviolima.manager.finance.controllers.users.response.LoginResponse;
import pt.flaviolima.manager.finance.model.RefreshTokenModel;
import pt.flaviolima.manager.finance.model.UserModel;
import pt.flaviolima.manager.finance.service.auth.AuthService;
import pt.flaviolima.manager.finance.service.user.*;

@Controller
@RequestMapping("/user")
public class UserController {

    private final UserService userService;
    private final AuthService authService;

    public UserController(UserService userService, AuthService authService) {
        this.userService = userService;
        this.authService = authService;
    }

    @GetMapping("/me")
    public void getMe(Authentication authentication) {
        UserModel userModel = (UserModel) authentication.getPrincipal();

        System.out.println(userModel.getUsername());


    }

    @PostMapping("/register")
    public ResponseEntity<Void> registerUser(@Valid @RequestBody RegisterUserRequest registerUserRequest) {
        try {
            userService.registerUser(
                    registerUserRequest.getUsername(),
                    registerUserRequest.getEmail(),
                    registerUserRequest.getPassword()
            );
        } catch (EmailAlreadyInUseException exception) {
            return ResponseEntity.status(HttpStatusCode.valueOf(409)).build();
        }
        return ResponseEntity.ok().build();

    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(@Valid @RequestBody LoginUserRequest loginUserRequest) {
        try {
           UserModel user = userService.getUserByEmailAndPassword(
                    loginUserRequest.getEmail(),
                    loginUserRequest.getPassword()
            );


            RefreshTokenModel refreshToken = authService.createRefreshToken(user);
            GenerateAccessTokenResult accessToken = authService.getAccessToken(refreshToken.getToken());
            LoginResponse loginResponse = new LoginResponse(refreshToken.getToken(), accessToken.getToken(), refreshToken.getExpireDate(), refreshToken.getExpireDate());
            return ResponseEntity.ok(loginResponse);

        } catch (EmailNotFoundException | InvalidPasswordException exception) {
            return ResponseEntity.status(HttpStatusCode.valueOf(401)).build();
        }

    }

    @GetMapping("/refresh")
    public ResponseEntity<GetAccessTokenResponse> getAccessToken(
            @RequestHeader("Authorization") String refreshToken
    ) {
        try {

            GenerateAccessTokenResult accessToken = authService.getAccessToken(refreshToken);

            GetAccessTokenResponse getAccessTokenResponse = new GetAccessTokenResponse(accessToken.getToken(), accessToken.getExpiration());

            return ResponseEntity.ok(getAccessTokenResponse);
        } catch (IllegalStateException exception) {
            return ResponseEntity.status(HttpStatusCode.valueOf(401)).build();
        }




    }

    @GetMapping("/logout")
    public ResponseEntity<Void> logoutUser(
            @RequestHeader("Authorization") String refreshToken
    ) {
        authService.revokeRefreshToken(refreshToken);
        return ResponseEntity.ok().build();

    }


}





