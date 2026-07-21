package pt.flaviolima.manager.finance.service.transactions;

public class NonExistingTransactionTypeException extends RuntimeException {
    public NonExistingTransactionTypeException(String message) {
        super(message);
    }
}
