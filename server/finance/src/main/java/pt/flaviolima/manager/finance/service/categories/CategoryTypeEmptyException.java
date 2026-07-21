package pt.flaviolima.manager.finance.service.categories;

public class CategoryTypeEmptyException extends RuntimeException {
    public CategoryTypeEmptyException(String message) {
        super(message);
    }
}
