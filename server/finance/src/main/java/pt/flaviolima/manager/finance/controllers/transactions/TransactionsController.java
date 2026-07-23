package pt.flaviolima.manager.finance.controllers.transactions;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import pt.flaviolima.manager.finance.controllers.transactions.request.CreateTransactionRequest;
import pt.flaviolima.manager.finance.controllers.transactions.request.UpdateTransactionRequest;
import pt.flaviolima.manager.finance.controllers.transactions.response.*;

import pt.flaviolima.manager.finance.model.*;
import pt.flaviolima.manager.finance.service.transactions.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/transactions")
public class TransactionsController {

    private final TransactionsService transactionsService;

    public TransactionsController(TransactionsService transactionsService) {
        this.transactionsService = transactionsService;
    }

    @PostMapping("/")
    public ResponseEntity<CreateTransactionResponse> createTransaction(
            @Valid @RequestBody CreateTransactionRequest createTransactionRequest,
            Authentication authentication
    ) {

        UserModel userModel = (UserModel) authentication.getPrincipal();


        TransactionsModel transactionsModel = transactionsService.createTransaction(
                createTransactionRequest,
                userModel
        );

        CategoriesModel categoriesModel = transactionsModel.getCategory();
        String category = categoriesModel.getTypeCategory();

        TransactionsDTO transactionsDTO = new TransactionsDTO(
                transactionsModel.getId(),
                transactionsModel.getValueTransactionCents(),
                transactionsModel.getTransactionType().getTypeTransaction(),
                transactionsModel.getCreatedAt(),
                transactionsModel.getUpdatedAt(),
                transactionsModel.getOccurredAt(),
                category,
                transactionsModel.getTitle(),
                transactionsModel.getAccount().getId(),
                transactionsModel.getTransactionDescription()

        );

        CreateTransactionResponse createTransactionResponse = new CreateTransactionResponse(transactionsDTO);


        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createTransactionResponse);


    }

    @GetMapping("/{id}")
    public ResponseEntity<GetTransactionByIdResponse> GetTransaction(Authentication authentication, @PathVariable("id") long transactionId) {


            UserModel userModel = (UserModel) authentication.getPrincipal();

            TransactionsModel transactionsModel = transactionsService.getTransaction(userModel, transactionId);

            TransactionsDTO transactionsDTO = new TransactionsDTO(
                    transactionsModel.getId(),
                    transactionsModel.getValueTransactionCents(),
                    transactionsModel.getTransactionType().getTypeTransaction(),
                    transactionsModel.getCreatedAt(),
                    transactionsModel.getUpdatedAt(),
                    transactionsModel.getOccurredAt(),
                    transactionsModel.getCategory().getTypeCategory(),
                    transactionsModel.getTitle(),
                    transactionsModel.getAccount().getId(),
                    transactionsModel.getTransactionDescription()

            );

            GetTransactionByIdResponse getTransactionResponseById = new GetTransactionByIdResponse(transactionsDTO);

            return ResponseEntity.ok(getTransactionResponseById);
        

    }

    @GetMapping("/")
    public ResponseEntity<GetTransactionResponse> getTransactions(
            Authentication authentication,
            @RequestParam(required = false) Long accountId,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) TransactionType type,
            @RequestParam(required = false) Instant startDate,
            @RequestParam(required = false) Instant endDate,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "occurredAt") String sort,
            @RequestParam(defaultValue = "desc") String order
    ) {
        if (page < 0 || size < 1 || size > 100) {
            return ResponseEntity.badRequest().build();
        }

        Sort.Direction direction = "asc".equalsIgnoreCase(order)
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;

        Pageable pageable = PageRequest.of(page, size, direction, sort);
        UserModel user = (UserModel) authentication.getPrincipal();


        Page<TransactionsModel> result = transactionsService.getFilteredTransactions(
                user, accountId, categoryId, type,
                startDate, endDate, search, pageable
        );

        List<TransactionsDTO> transactions = result.getContent()
                .stream()
                .map(this::toDto)
                .toList();

        return ResponseEntity.ok(new GetTransactionResponse(transactions));

    }

    @GetMapping("/period")
    public ResponseEntity<GetTransactionResponse> getTransactionsByPeriod(
            Authentication authentication,
            @RequestParam Instant startDate,
            @RequestParam Instant endDate
    ) {

            UserModel userModel = (UserModel) authentication.getPrincipal();
            List<TransactionsModel> transactionsModel = transactionsService
                    .getTransactionsByPeriod(userModel, startDate, endDate);
            List<TransactionsDTO> transactions = new ArrayList<>();

            for (TransactionsModel model : transactionsModel) {
                transactions.add(toDto(model));
            }

            return ResponseEntity.ok(new GetTransactionResponse(transactions));

    }

    @PutMapping("/")
    public ResponseEntity<UpdateTransactionResponse> UpdateTransaction(Authentication authentication, @Valid @RequestBody UpdateTransactionRequest updateTransactionRequest) {





            UserModel userModel = (UserModel) authentication.getPrincipal();
            TransactionsModel transactionsModel = transactionsService.updateTransaction(userModel, updateTransactionRequest);

            TransactionsDTO transactionsDTO = new TransactionsDTO(
                    transactionsModel.getId(),
                    transactionsModel.getValueTransactionCents(),
                    transactionsModel.getTransactionType().getTypeTransaction(),
                    transactionsModel.getCreatedAt(),
                    transactionsModel.getUpdatedAt(),
                    transactionsModel.getOccurredAt(),
                    transactionsModel.getCategory().getTypeCategory(),
                    transactionsModel.getTitle(),
                    transactionsModel.getAccount().getId(),
                    transactionsModel.getTransactionDescription()

            );

            UpdateTransactionResponse updateTransactionResponse = new UpdateTransactionResponse(transactionsDTO);

            return ResponseEntity.ok(updateTransactionResponse);


    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(
            Authentication authentication,
            @PathVariable("id") long transactionModelId
    ) {
        UserModel userModel = (UserModel) authentication.getPrincipal();


            transactionsService.deleteTransaction(userModel, transactionModelId);


        return ResponseEntity.noContent().build();
    }

    private TransactionsDTO toDto(TransactionsModel transaction) {
        return new TransactionsDTO(
                transaction.getId(),
                transaction.getValueTransactionCents(),
                transaction.getTransactionType().getTypeTransaction(),
                transaction.getCreatedAt(),
                transaction.getUpdatedAt(),
                transaction.getOccurredAt(),
                transaction.getCategory().getTypeCategory(),
                transaction.getTitle(),
                transaction.getAccount().getId(),
                transaction.getTransactionDescription()
        );
    }
}
