package pt.flaviolima.manager.finance.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pt.flaviolima.manager.finance.service.accounts.AccountDoesNotBelongToUserException;
import pt.flaviolima.manager.finance.service.accounts.AccountNotFoundException;
import pt.flaviolima.manager.finance.service.accounts.RequiredAccountFieldEmptyException;
import pt.flaviolima.manager.finance.service.accounts.TitleAlreadyInUseException;
import pt.flaviolima.manager.finance.service.accounts.TypeAccountNullException;
import pt.flaviolima.manager.finance.service.budget.BudgetDoesNotExistException;
import pt.flaviolima.manager.finance.service.budget.BudgetNotFoundException;
import pt.flaviolima.manager.finance.service.budget.BudgetTitleAlreadyInUseException;
import pt.flaviolima.manager.finance.service.categories.CategoryAlreadyExistsException;
import pt.flaviolima.manager.finance.service.categories.CategoryDoesNotBelongToUserException;
import pt.flaviolima.manager.finance.service.categories.CategoryNotFoundException;
import pt.flaviolima.manager.finance.service.categories.CategoryTypeEmptyException;
import pt.flaviolima.manager.finance.service.transactions.InvalidAccountCategoryOrTypeException;
import pt.flaviolima.manager.finance.service.transactions.NegativeTransactionValueException;
import pt.flaviolima.manager.finance.service.transactions.NonExistingTransactionTypeException;
import pt.flaviolima.manager.finance.service.transactions.TransactionNotFoundException;
import pt.flaviolima.manager.finance.service.user.EmailAlreadyInUseException;
import pt.flaviolima.manager.finance.service.user.EmailNotFoundException;
import pt.flaviolima.manager.finance.service.user.InvalidPasswordException;

import java.time.Instant;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler({
            TransactionNotFoundException.class,
            CategoryNotFoundException.class,
            AccountNotFoundException.class,
            BudgetNotFoundException.class,
            BudgetDoesNotExistException.class,
            NonExistingTransactionTypeException.class
    })
    public ResponseEntity<ApiError> handleNotFound(
            RuntimeException exception,
            HttpServletRequest request
    ) {
        return error(HttpStatus.NOT_FOUND, exception.getMessage(), request, Map.of());
    }

    @ExceptionHandler({
            NegativeTransactionValueException.class,
            InvalidAccountCategoryOrTypeException.class,
            RequiredAccountFieldEmptyException.class,
            CategoryTypeEmptyException.class,
            TypeAccountNullException.class,
            IllegalArgumentException.class
    })
    public ResponseEntity<ApiError> handleBadRequest(
            RuntimeException exception,
            HttpServletRequest request
    ) {
        return error(HttpStatus.BAD_REQUEST, exception.getMessage(), request, Map.of());
    }

    @ExceptionHandler({
            CategoryAlreadyExistsException.class,
            TitleAlreadyInUseException.class,
            BudgetTitleAlreadyInUseException.class,
            EmailAlreadyInUseException.class
    })
    public ResponseEntity<ApiError> handleConflict(
            RuntimeException exception,
            HttpServletRequest request
    ) {
        return error(HttpStatus.CONFLICT, exception.getMessage(), request, Map.of());
    }

    @ExceptionHandler({
            CategoryDoesNotBelongToUserException.class,
            AccountDoesNotBelongToUserException.class
    })
    public ResponseEntity<ApiError> handleForbidden(
            RuntimeException exception,
            HttpServletRequest request
    ) {
        return error(HttpStatus.FORBIDDEN, exception.getMessage(), request, Map.of());
    }

    @ExceptionHandler({
            EmailNotFoundException.class,
            InvalidPasswordException.class
    })
    public ResponseEntity<ApiError> handleUnauthorized(
            RuntimeException exception,
            HttpServletRequest request
    ) {
        return error(HttpStatus.UNAUTHORIZED, exception.getMessage(), request, Map.of());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(
            MethodArgumentNotValidException exception,
            HttpServletRequest request
    ) {
        Map<String, String> fields = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .collect(Collectors.toMap(
                        error -> error.getField(),
                        error -> error.getDefaultMessage(),
                        (first, ignored) -> first
                ));

        return error(HttpStatus.BAD_REQUEST, "Validation failed", request, fields);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiError> handleInvalidJson(
            HttpMessageNotReadableException exception,
            HttpServletRequest request
    ) {
        return error(HttpStatus.BAD_REQUEST, "Invalid JSON request body", request, Map.of());
    }

    private ResponseEntity<ApiError> error(
            HttpStatus status,
            String message,
            HttpServletRequest request,
            Map<String, String> fields
    ) {
        ApiError body = new ApiError(
                Instant.now(),
                status.value(),
                status.getReasonPhrase(),
                message,
                request.getRequestURI(),
                fields
        );

        return ResponseEntity.status(status).body(body);
    }

    public record ApiError(
            Instant timestamp,
            int status,
            String error,
            String message,
            String path,
            Map<String, String> fields
    ) {
    }
}
