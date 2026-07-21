package pt.flaviolima.manager.finance.controllers.accounts.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class CreateAccountRequest {

    @NotBlank(message = "Title is required")
    @JsonProperty("title")
    private String title;
    @JsonProperty("descriptionAccount")
    private String descriptionAccount;
    @NotBlank
    @Positive
    private long typeAccountModelId;



    public CreateAccountRequest() {
    }

    public CreateAccountRequest(String title, String descriptionAccount, long typeAccountModelId) {
        this.title = title;
        this.descriptionAccount = descriptionAccount;
        this.typeAccountModelId = typeAccountModelId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescriptionAccount() {
        return descriptionAccount;
    }

    public void setDescriptionAccount(String descriptionAccount) {
        this.descriptionAccount = descriptionAccount;
    }

    public long getTypeAccountModelId() {
        return typeAccountModelId;
    }

    public void setTypeAccountModelId(long typeAccountModelId) {
        this.typeAccountModelId = typeAccountModelId;
    }
}
