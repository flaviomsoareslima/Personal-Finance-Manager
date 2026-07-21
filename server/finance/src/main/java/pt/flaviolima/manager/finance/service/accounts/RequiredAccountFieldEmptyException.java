package pt.flaviolima.manager.finance.service.accounts;

public class RequiredAccountFieldEmptyException extends RuntimeException {
    public RequiredAccountFieldEmptyException(String message) {
        super(message);
    }
}
