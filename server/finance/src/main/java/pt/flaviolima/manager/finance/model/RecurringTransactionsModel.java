package pt.flaviolima.manager.finance.model;

import jakarta.persistence.*;


@Entity
public class RecurringTransactionsModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private long id;
    @Column(name = "value_transaction", nullable = false)
    private float valueTransaction;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "transaction_type_id", nullable = false)
    private TransactionTypesModel transactionType;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private CategoriesModel category;
    @Column(name = "description_recurring_transaction", nullable = false)
    private String descriptionRecurringTransaction;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserModel user;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "recurring_unit", nullable = false)
    private RecurringUnitsModel recurringUnit;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private AccountsModel account;

    public RecurringTransactionsModel() {
    }

    public RecurringTransactionsModel(long id, float valueTransaction, TransactionTypesModel transactionType, CategoriesModel category, String descriptionRecurringTransaction, UserModel user, RecurringUnitsModel recurringUnit, AccountsModel account) {
        this.id = id;
        this.valueTransaction = valueTransaction;
        this.transactionType = transactionType;
        this.category = category;
        this.descriptionRecurringTransaction = descriptionRecurringTransaction;
        this.user = user;
        this.recurringUnit = recurringUnit;
        this.account = account;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public float getValueTransaction() {
        return valueTransaction;
    }

    public void setValueTransaction(float valueTransaction) {
        this.valueTransaction = valueTransaction;
    }

    public TransactionTypesModel getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionTypesModel transactionType) {
        this.transactionType = transactionType;
    }

    public CategoriesModel getCategory() {
        return category;
    }

    public void setCategory(CategoriesModel category) {
        this.category = category;
    }

    public String getDescriptionRecurringTransaction() {
        return descriptionRecurringTransaction;
    }

    public void setDescriptionRecurringTransaction(String descriptionRecurringTransaction) {
        this.descriptionRecurringTransaction = descriptionRecurringTransaction;
    }

    public UserModel getUser() {
        return user;
    }

    public void setUser(UserModel user) {
        this.user = user;
    }

    public RecurringUnitsModel getRecurringUnit() {
        return recurringUnit;
    }

    public void setRecurringUnit(RecurringUnitsModel recurringUnit) {
        this.recurringUnit = recurringUnit;
    }

    public AccountsModel getAccount() {
        return account;
    }

    public void setAccount(AccountsModel account) {
        this.account = account;
    }
}
