package pt.flaviolima.manager.finance.controllers.transactions;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.function.EntityResponse;
import pt.flaviolima.manager.finance.controllers.categories.response.UpdateCategoriesResponse;
import pt.flaviolima.manager.finance.controllers.transactions.request.CreateTransactionRequest;
import pt.flaviolima.manager.finance.controllers.transactions.request.UpdateTransactionRequest;
import pt.flaviolima.manager.finance.controllers.transactions.response.*;

import pt.flaviolima.manager.finance.model.*;
import pt.flaviolima.manager.finance.service.categories.CategoryDoesNotBelongToUserException;
import pt.flaviolima.manager.finance.service.categories.CategoryNotFoundException;
import pt.flaviolima.manager.finance.service.transactions.*;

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

        try {
            UserModel userModel = (UserModel) authentication.getPrincipal();


            TransactionsModel transactionsModel = transactionsService.createTransaction(
                    createTransactionRequest,
                    userModel
            );

            TransactionTypesModel transactionTypesModel = transactionsModel.getTransactionType();
            String transactionType = transactionTypesModel.getTypeTransaction();

            CategoriesModel categoriesModel = transactionsModel.getCategory();
            String category = categoriesModel.getTypeCategory();
            AccountsModel accountsModel = transactionsModel.getAccount();
            long accountsModelId = accountsModel.getId();

            TransactionsDTO transactionsDTO = new TransactionsDTO(
                  transactionsModel.getId(),
                    transactionsModel.getValueTransactionCents(),
                    transactionType,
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

        } catch (InvalidAccountCategoryOrTypeException | NegativeTransactionValueException |
                 NoIncomeNorExpenseSelectedException | CategoryDoesNotBelongToUserException exception) {
            return ResponseEntity.status(HttpStatusCode.valueOf(409)).build();
        }


    }

    @GetMapping("/{id}")
    public ResponseEntity<GetTransactionByIdResponse> GetTransaction(Authentication authentication, @PathVariable("id") long transactionId) {

        try {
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
        } catch (TransactionNotFoundException exception) {
            return ResponseEntity.status(HttpStatusCode.valueOf(409)).build();
        }

    }

    @GetMapping("/")
    public ResponseEntity<GetTransactionResponse> GetTransactions(Authentication authentication) {
        UserModel userModel = (UserModel) authentication.getPrincipal();

        List<TransactionsModel> transactionsModel = transactionsService.getTransactions(userModel);
        List<TransactionsDTO> transactions = new ArrayList<>();

        for(TransactionsModel model : transactionsModel) {
            TransactionsDTO transactionsDTO = new TransactionsDTO(
                    model.getId(),
                    model.getValueTransactionCents(),
                    model.getTransactionType().getTypeTransaction(),
                    model.getCreatedAt(),
                    model.getUpdatedAt(),
                    model.getOccurredAt(),
                    model.getCategory().getTypeCategory(),
                    model.getTitle(),
                    model.getAccount().getId(),
                    model.getTransactionDescription()
            );
            transactions.add(transactionsDTO);
        }



        GetTransactionResponse getTransactionResponse = new GetTransactionResponse(transactions);

        return ResponseEntity.ok(getTransactionResponse);
    }

    @PutMapping("/")
    public ResponseEntity<UpdateTransactionResponse> UpdateTransaction(Authentication authentication, @Valid @RequestBody UpdateTransactionRequest updateTransactionRequest) {



        try {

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

        } catch (TransactionNotFoundException | NonExistingTransactionTypeException | CategoryNotFoundException exception){
            return ResponseEntity.status(HttpStatusCode.valueOf(409)).build();
        }


    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(
            Authentication authentication,
            @PathVariable("id") long transactionModelId
    ) {
        UserModel userModel = (UserModel) authentication.getPrincipal();

        try {
            transactionsService.deleteTransaction(userModel, transactionModelId);
        } catch(TransactionNotFoundException exception){
            return ResponseEntity.status(HttpStatusCode.valueOf(403)).build();
        }

        return ResponseEntity.noContent().build();
    }
}
