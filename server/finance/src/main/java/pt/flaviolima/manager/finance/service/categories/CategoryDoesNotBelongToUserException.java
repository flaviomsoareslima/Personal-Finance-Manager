package pt.flaviolima.manager.finance.service.categories;

public class CategoryDoesNotBelongToUserException extends RuntimeException {
    public CategoryDoesNotBelongToUserException(String message) {
        super(message);
    }
}
