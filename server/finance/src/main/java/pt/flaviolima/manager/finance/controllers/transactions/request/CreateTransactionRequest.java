package pt.flaviolima.manager.finance.controllers.transactions.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.time.Instant;

public class CreateTransactionRequest {

    @Positive
    private Long valueTransactionCents;

    @Positive
    private long transactionTypeId;

    @Positive
    private long categoryId;

    @Positive
    private long accountId;

    private Instant occurredAt;

    @NotBlank
    private String title;

    @NotBlank
    private String transactionDescription;

    public CreateTransactionRequest() {
    }

    public CreateTransactionRequest(Long valueTransactionCents, long transactionTypeId, long categoryId, long accountId, String title, String transactionDescription) {
        this.valueTransactionCents = valueTransactionCents;
        this.transactionTypeId = transactionTypeId;
        this.categoryId = categoryId;
        this.accountId = accountId;
        this.title = title;
        this.transactionDescription = transactionDescription;
    }

    public Long getValueTransactionCents() {
        return valueTransactionCents;
    }

    public void setValueTransactionCents(Long valueTransactionCents) {
        this.valueTransactionCents = valueTransactionCents;
    }

    public long getTransactionTypeId() {
        return transactionTypeId;
    }

    public void setTransactionTypeId(long transactionTypeId) {
        this.transactionTypeId = transactionTypeId;
    }

    public long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(long categoryId) {
        this.categoryId = categoryId;
    }

    public long getAccountId() {
        return accountId;
    }

    public void setAccountId(long accountId) {
        this.accountId = accountId;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }

    public void setOccurredAt(Instant occurredAt) {
        this.occurredAt = occurredAt;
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
