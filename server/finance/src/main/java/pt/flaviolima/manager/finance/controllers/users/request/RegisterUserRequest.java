package pt.flaviolima.manager.finance.controllers.users.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterUserRequest {

    @Size(message = "username must have between 3 and 20 characters", min = 3, max = 20)
    @NotBlank(message = "username is required")
    @JsonProperty("username")
    private String username;

    @Email(message = "email must be valid")
    @NotBlank(message = "email is required")
    @JsonProperty("email")
    private String email;

    @Size(message = "password must have between 5 and 70 characters", min = 5, max = 70)
    @NotBlank(message = "password is required")
    @JsonProperty("password")
    private String password;

    public RegisterUserRequest() {
    }

    public RegisterUserRequest(String email, String username, String password) {
        this.email = email;
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
