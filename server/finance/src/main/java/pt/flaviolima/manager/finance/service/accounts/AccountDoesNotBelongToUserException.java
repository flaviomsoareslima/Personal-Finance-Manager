package pt.flaviolima.manager.finance.service.accounts;

public class AccountDoesNotBelongToUserException extends RuntimeException {
    public AccountDoesNotBelongToUserException(String message) {
        super(message);
    }
}
