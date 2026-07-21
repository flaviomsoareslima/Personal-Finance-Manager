package pt.flaviolima.manager.finance.model;

import jakarta.persistence.*;
import org.hibernate.annotations.UpdateTimestamp;


import java.time.Instant;

@Entity
public class AccountsModel {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private long id;
    @Column(name = "title", nullable = false)
    private String title;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserModel user;
    @Column(name = "description_account", nullable = false)
    private String descriptionAccount;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "type_account_id", nullable = false)
    private TypeAccountModel typeAccount;
    @Column(name = "balance", nullable = false)
    private long balanceCents;
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    public AccountsModel() {
    }

    public AccountsModel(long id, String title, UserModel user, String descriptionAccount, TypeAccountModel typeAccount, long balanceCents, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.title = title;
        this.user = user;
        this.descriptionAccount = descriptionAccount;
        this.typeAccount = typeAccount;
        this.balanceCents = balanceCents;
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

    public UserModel getUser() {
        return user;
    }

    public void setUser(UserModel user) {
        this.user = user;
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

    public long getBalanceCents() {
        return balanceCents;
    }

    public void setBalanceCents(long balance) {
        this.balanceCents = balance;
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
