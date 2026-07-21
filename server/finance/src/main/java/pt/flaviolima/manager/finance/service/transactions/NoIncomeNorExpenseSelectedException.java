package pt.flaviolima.manager.finance.service.transactions;

public class NoIncomeNorExpenseSelectedException extends RuntimeException {
    public NoIncomeNorExpenseSelectedException(String message) {
        super(message);
    }
}
