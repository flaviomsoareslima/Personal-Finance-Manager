package pt.flaviolima.manager.finance.controllers.transfers.request;

import jakarta.validation.constraints.Positive;

public class CreateTransferRequest {

    @Positive
    private long sourceAccountId;

    @Positive
    private long destinationAccountId;

    @Positive
    private long amountCents;

    public CreateTransferRequest() {
    }

    public CreateTransferRequest(long sourceAccountId, long destinationAccountId, long amountCents) {
        this.sourceAccountId = sourceAccountId;
        this.destinationAccountId = destinationAccountId;
        this.amountCents = amountCents;
    }

    public long getSourceAccountId() {
        return sourceAccountId;
    }

    public void setSourceAccountId(long sourceAccountId) {
        this.sourceAccountId = sourceAccountId;
    }

    public long getDestinationAccountId() {
        return destinationAccountId;
    }

    public void setDestinationAccountId(long destinationAccountId) {
        this.destinationAccountId = destinationAccountId;
    }

    public long getAmountCents() {
        return amountCents;
    }

    public void setAmountCents(long amountCents) {
        this.amountCents = amountCents;
    }
}
