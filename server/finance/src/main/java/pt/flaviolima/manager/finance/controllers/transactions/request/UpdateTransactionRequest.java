package pt.flaviolima.manager.finance.controllers.transactions.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import pt.flaviolima.manager.finance.model.AccountsModel;
import pt.flaviolima.manager.finance.model.CategoriesModel;
import pt.flaviolima.manager.finance.model.TransactionTypesModel;

import java.time.Instant;

public class UpdateTransactionRequest {

    @Positive
    private long id;
    @Positive
    private Long valueTransactionCents;
    private String transactionType;
    private Instant occurredAt;
    private String category;
    private String title;
    private String transactionDescription;

    public UpdateTransactionRequest() {
    }

    public UpdateTransactionRequest(long id, Long valueTransactionCents, String transactionType, Instant occurredAt, String category, String title, String transactionDescription) {
        this.id = id;
        this.valueTransactionCents = valueTransactionCents;
        this.transactionType = transactionType;
        this.occurredAt = occurredAt;
        this.category = category;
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

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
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

    public String getTransactionDescription() {
        return transactionDescription;
    }

    public void setTransactionDescription(String transactionDescription) {
        this.transactionDescription = transactionDescription;
    }
}
