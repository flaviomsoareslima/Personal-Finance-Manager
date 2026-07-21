package pt.flaviolima.manager.finance.service.accounts;

public class AccountNotFoundException extends RuntimeException {
    public AccountNotFoundException(String message) {
        super(message);
    }
}
