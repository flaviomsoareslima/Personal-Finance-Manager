package pt.flaviolima.manager.finance.controllers.transactions.response;

import java.math.BigDecimal;
import java.time.Instant;

public class TransactionsDTO {

    private long id;
    private long valueTransactionCents;
    private String transactionType;
    private Instant createAt;
    private Instant updateAt;
    private Instant occurredAt;
    private String category;
    private String title;
    private long accountId;
    private String transactionDescription;

    public TransactionsDTO() {
    }

    public TransactionsDTO(long id, long valueTransactionCents, String transactionType, Instant createAt, Instant updateAt, Instant occurredAt, String category, String title, long accountId, String transactionDescription) {
        this.id = id;
        this.valueTransactionCents = valueTransactionCents;
        this.transactionType = transactionType;
        this.createAt = createAt;
        this.updateAt = updateAt;
        this.occurredAt = occurredAt;
        this.category = category;
        this.title = title;
        this.accountId = accountId;
        this.transactionDescription = transactionDescription;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getValueTransactionCents() {
        return valueTransactionCents;
    }

    public void setValueTransactionCents(long valueTransactionCents) {
        this.valueTransactionCents = valueTransactionCents;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public Instant getCreateAt() {
        return createAt;
    }

    public void setCreateAt(Instant createAt) {
        this.createAt = createAt;
    }

    public Instant getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(Instant updateAt) {
        this.updateAt = updateAt;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }

    public void setOccurredAt(Instant occurredAt) {
        this.occurredAt = occurredAt;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public long getAccountId() {
        return accountId;
    }

    public void setAccountId(long accountId) {
        this.accountId = accountId;
    }

    public String getTransactionDescription() {
        return transactionDescription;
    }

    public void setTransactionDescription(String transactionDescription) {
        this.transactionDescription = transactionDescription;
    }
}
