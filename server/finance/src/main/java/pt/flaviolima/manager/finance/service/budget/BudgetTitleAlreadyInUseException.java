package pt.flaviolima.manager.finance.service.budget;

public class BudgetTitleAlreadyInUseException extends RuntimeException {
    public BudgetTitleAlreadyInUseException(String message) {
        super(message);
    }
}
