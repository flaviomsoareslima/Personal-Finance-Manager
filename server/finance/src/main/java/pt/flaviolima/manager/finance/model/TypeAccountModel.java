package pt.flaviolima.manager.finance.model;

import jakarta.persistence.*;


@Entity
public class TypeAccountModel {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private long id;
    @Column(name = "type_account", nullable = false, unique = true)
    private String typeAccount;

    public TypeAccountModel() {
    }

    public TypeAccountModel(long id, String typeAccount) {
        this.id = id;
        this.typeAccount = typeAccount;
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTypeAccount() {
        return typeAccount;
    }

    public void setTypeAccount(String typeAccount) {
        this.typeAccount = typeAccount;
    }
}
