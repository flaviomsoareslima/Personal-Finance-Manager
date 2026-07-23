package pt.flaviolima.manager.finance.controllers.recurringtransactions;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import pt.flaviolima.manager.finance.controllers.recurringtransactions.request.CreateRecurringTransactionRequest;
import pt.flaviolima.manager.finance.controllers.recurringtransactions.response.CreateRecurringTransactionResponse;
import pt.flaviolima.manager.finance.model.RecurringTransactionsModel;
import pt.flaviolima.manager.finance.model.UserModel;
import pt.flaviolima.manager.finance.service.recurringtransactions.RecurringTransactionsService;

@Controller
@RequestMapping("/recurring-transactions")
public class RecurringTransactionsController {

    private final RecurringTransactionsService recurringTransactionsService;

    public RecurringTransactionsController(RecurringTransactionsService recurringTransactionsService) {
        this.recurringTransactionsService = recurringTransactionsService;
    }

    @PostMapping
    public ResponseEntity<CreateRecurringTransactionResponse> createRecurringTransaction(
            @Valid @RequestBody CreateRecurringTransactionRequest request,
            Authentication authentication
    ) {
        UserModel user = (UserModel) authentication.getPrincipal();
        RecurringTransactionsModel recurringTransaction = recurringTransactionsService
                .createRecurringTransaction(request, user);

        CreateRecurringTransactionResponse response = new CreateRecurringTransactionResponse(
                recurringTransaction.getId(),
                recurringTransaction.getValueTransactionCents(),
                recurringTransaction.getTransactionType().getTypeTransaction(),
                recurringTransaction.getCategory().getId(),
                recurringTransaction.getAccount().getId(),
                recurringTransaction.getTitle(),
                recurringTransaction.getDescriptionRecurringTransaction(),
                recurringTransaction.getRecurringUnit().getTypeRecurringUnit(),
                recurringTransaction.getNextRunAt(),
                recurringTransaction.isActive()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
