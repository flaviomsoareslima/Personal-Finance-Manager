package pt.flaviolima.manager.finance.controllers.accounts.response;

import pt.flaviolima.manager.finance.model.TypeAccountModel;

import java.time.Instant;

public class AccountDTO {


    private long id;
    private String title;
    private String descriptionAccount;
    private TypeAccountModel typeAccount;
    private float balance;
    private Instant createdAt;
    private Instant updatedAt;

    public AccountDTO() {
    }

    public AccountDTO(long id, String title, String descriptionAccount, TypeAccountModel typeAccount, float balance, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.title = title;
        this.descriptionAccount = descriptionAccount;
        this.typeAccount = typeAccount;
        this.balance = balance;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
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

    public TypeAccountModel getTypeAccount() {
        return typeAccount;
    }

    public void setTypeAccount(TypeAccountModel typeAccount) {
        this.typeAccount = typeAccount;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
