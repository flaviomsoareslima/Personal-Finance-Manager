package pt.flaviolima.manager.finance.service.transfers;

public record TransferResult(
        long sourceAccountId,
        long destinationAccountId,
        long amountCents,
        long sourceBalanceCents,
        long destinationBalanceCents
) {
}
