package pt.flaviolima.manager.finance.service.budget;

public class BudgetDoesNotExistException extends RuntimeException {
    public BudgetDoesNotExistException(String message) {
        super(message);
    }
}
