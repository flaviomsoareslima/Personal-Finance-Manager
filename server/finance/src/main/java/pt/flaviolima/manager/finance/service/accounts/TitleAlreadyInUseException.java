package pt.flaviolima.manager.finance.service.accounts;

public class TitleAlreadyInUseException extends RuntimeException {
    public TitleAlreadyInUseException(String message) {
        super(message);
    }
}
