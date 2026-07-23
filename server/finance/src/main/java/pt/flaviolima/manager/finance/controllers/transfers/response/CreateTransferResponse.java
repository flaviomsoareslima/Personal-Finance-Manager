package pt.flaviolima.manager.finance.controllers.transfers.response;

public class CreateTransferResponse {

    private final long sourceAccountId;
    private final long destinationAccountId;
    private final long amountCents;
    private final long sourceBalanceCents;
    private final long destinationBalanceCents;

    public CreateTransferResponse(
            long sourceAccountId,
            long destinationAccountId,
            long amountCents,
            long sourceBalanceCents,
            long destinationBalanceCents
    ) {
        this.sourceAccountId = sourceAccountId;
        this.destinationAccountId = destinationAccountId;
        this.amountCents = amountCents;
        this.sourceBalanceCents = sourceBalanceCents;
        this.destinationBalanceCents = destinationBalanceCents;
    }

    public long getSourceAccountId() {
        return sourceAccountId;
    }

    public long getDestinationAccountId() {
        return destinationAccountId;
    }

    public long getAmountCents() {
        return amountCents;
    }

    public long getSourceBalanceCents() {
        return sourceBalanceCents;
    }

    public long getDestinationBalanceCents() {
        return destinationBalanceCents;
    }
}
