package pt.flaviolima.manager.finance.service.transactions;

public class InvalidAccountCategoryOrTypeException extends RuntimeException {
    public InvalidAccountCategoryOrTypeException(String message) {
        super(message);
    }
}
