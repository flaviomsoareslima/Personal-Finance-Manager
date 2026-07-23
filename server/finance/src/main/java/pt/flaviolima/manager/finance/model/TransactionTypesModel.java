package pt.flaviolima.manager.finance.model;

import jakarta.persistence.*;


@Entity
public class TransactionTypesModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private long id;
    @Enumerated(EnumType.STRING)
    @Column(name = "type_transaction", nullable = false, unique = true)
    private TransactionType typeTransaction;

    public TransactionTypesModel() {
    }

    public TransactionTypesModel(long id, TransactionType typeTransaction) {
        this.id = id;
        this.typeTransaction = typeTransaction;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public TransactionType getTypeTransaction() {
        return typeTransaction;
    }

    public void setTypeTransaction(TransactionType typeTransaction) {
        this.typeTransaction = typeTransaction;
    }
}
