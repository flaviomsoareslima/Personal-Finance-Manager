package pt.flaviolima.manager.finance.controllers.accounts.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class UpdateAccountRequest {

    @JsonProperty("id")
    @NotBlank
    @Positive
    private long id;
    @JsonProperty("title")
    @NotBlank
    private String title;
    @JsonProperty("description_account")
    private String descriptionAccount;
    @JsonProperty("balance")

    private long balanceCents;

    public UpdateAccountRequest() {
    }

    public UpdateAccountRequest(long id, String title, String descriptionAccount, long balanceCents) {
        this.id = id;
        this.title = title;
        this.descriptionAccount = descriptionAccount;
        this.balanceCents = balanceCents;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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

    public long getBalanceCents() {
        return balanceCents;
    }

    public void setBalanceCents(long balanceCents) {
        this.balanceCents = balanceCents;
    }
}
