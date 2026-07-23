package pt.flaviolima.manager.finance.controllers.transactions.request;

import jakarta.validation.constraints.Positive;
import pt.flaviolima.manager.finance.model.TransactionType;

import java.time.Instant;

public class UpdateTransactionRequest {

    @Positive
    private long id;
    @Positive
    private Long valueTransactionCents;
    private TransactionType transactionType;
    private Instant occurredAt;

    private long categoryId;
    private String title;
    private String transactionDescription;

    public UpdateTransactionRequest() {
    }

    public UpdateTransactionRequest(long id, Long valueTransactionCents, TransactionType transactionType, Instant occurredAt, long categoryId, String title, String transactionDescription) {
        this.id = id;
        this.valueTransactionCents = valueTransactionCents;
        this.transactionType = transactionType;
        this.occurredAt = occurredAt;
        this.categoryId = categoryId;
        this.title = title;
        this.transactionDescription = transactionDescription;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Long getValueTransactionCents() {
        return valueTransactionCents;
    }

    public void setValueTransactionCents(Long valueTransactionCents) {
        this.valueTransactionCents = valueTransactionCents;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }

    public void setOccurredAt(Instant occurredAt) {
        this.occurredAt = occurredAt;
    }

    public long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(long categoryId) {
        this.categoryId = categoryId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTransactionDescription() {
        return transactionDescription;
    }

    public void setTransactionDescription(String transactionDescription) {
        this.transactionDescription = transactionDescription;
    }
}
