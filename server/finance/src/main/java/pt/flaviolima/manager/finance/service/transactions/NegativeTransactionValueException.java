package pt.flaviolima.manager.finance.service.transactions;

public class NegativeTransactionValueException extends RuntimeException {
    public NegativeTransactionValueException(String message) {
        super(message);
    }
}
