package pt.flaviolima.manager.finance.model;

import jakarta.persistence.*;


@Entity
public class TransactionTypesModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private long id;
    @Column(name = "type_transaction", nullable = false, unique = true)
    private String typeTransaction;

    public TransactionTypesModel() {
    }

    public TransactionTypesModel(long id, String typeTransaction) {
        this.id = id;
        this.typeTransaction = typeTransaction;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTypeTransaction() {
        return typeTransaction;
    }

    public void setTypeTransaction(String typeTransaction) {
        this.typeTransaction = typeTransaction;
    }
}
