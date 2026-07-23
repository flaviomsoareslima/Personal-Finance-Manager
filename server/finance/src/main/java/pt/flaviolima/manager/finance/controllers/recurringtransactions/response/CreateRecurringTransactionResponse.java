package pt.flaviolima.manager.finance.controllers.recurringtransactions.response;

import pt.flaviolima.manager.finance.model.RecurringUnit;
import pt.flaviolima.manager.finance.model.TransactionType;

import java.time.Instant;

public class CreateRecurringTransactionResponse {

    private final long id;
    private final long valueTransactionCents;
    private final TransactionType transactionType;
    private final long categoryId;
    private final long accountId;
    private final String title;
    private final String description;
    private final RecurringUnit recurringUnit;
    private final Instant nextRunAt;
    private final boolean active;

    public CreateRecurringTransactionResponse(
            long id,
            long valueTransactionCents,
            TransactionType transactionType,
            long categoryId,
            long accountId,
            String title,
            String description,
            RecurringUnit recurringUnit,
            Instant nextRunAt,
            boolean active
    ) {
        this.id = id;
        this.valueTransactionCents = valueTransactionCents;
        this.transactionType = transactionType;
        this.categoryId = categoryId;
        this.accountId = accountId;
        this.title = title;
        this.description = description;
        this.recurringUnit = recurringUnit;
        this.nextRunAt = nextRunAt;
        this.active = active;
    }

    public long getId() {
        return id;
    }

    public long getValueTransactionCents() {
        return valueTransactionCents;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public long getCategoryId() {
        return categoryId;
    }

    public long getAccountId() {
        return accountId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public RecurringUnit getRecurringUnit() {
        return recurringUnit;
    }

    public Instant getNextRunAt() {
        return nextRunAt;
    }

    public boolean isActive() {
        return active;
    }
}
