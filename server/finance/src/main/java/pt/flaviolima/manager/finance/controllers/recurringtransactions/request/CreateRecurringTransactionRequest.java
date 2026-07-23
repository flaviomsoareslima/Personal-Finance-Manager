package pt.flaviolima.manager.finance.controllers.recurringtransactions.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import pt.flaviolima.manager.finance.model.RecurringUnit;

import java.time.Instant;

public class CreateRecurringTransactionRequest {

    @Positive
    private long valueTransactionCents;

    @Positive
    private long transactionTypeId;

    @Positive
    private long categoryId;

    @Positive
    private long accountId;

    @NotBlank
    private String title;

    @NotBlank
    private String description;

    @NotNull
    private RecurringUnit recurringUnit;

    @NotNull
    private Instant firstRunAt;

    public CreateRecurringTransactionRequest() {
    }

    public long getValueTransactionCents() {
        return valueTransactionCents;
    }

    public void setValueTransactionCents(long valueTransactionCents) {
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public RecurringUnit getRecurringUnit() {
        return recurringUnit;
    }

    public void setRecurringUnit(RecurringUnit recurringUnit) {
        this.recurringUnit = recurringUnit;
    }

    public Instant getFirstRunAt() {
        return firstRunAt;
    }

    public void setFirstRunAt(Instant firstRunAt) {
        this.firstRunAt = firstRunAt;
    }
}
