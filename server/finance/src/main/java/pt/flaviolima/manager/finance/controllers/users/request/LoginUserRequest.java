package pt.flaviolima.manager.finance.controllers.users.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginUserRequest {


    @Email(message = "email must be valid")
    @NotBlank(message = "email is required")
    @JsonProperty("email")
    private String email;

    @Size(message = "password must have between 5 and 70 characters", min = 5, max = 70)
    @NotBlank(message = "password is required")
    @JsonProperty("password")
    private String password;

    public LoginUserRequest() {
    }

    public LoginUserRequest(String email, String password) {
        this.email = email;
        this.password = password;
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
