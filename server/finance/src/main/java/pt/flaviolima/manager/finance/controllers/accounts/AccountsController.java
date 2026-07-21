package pt.flaviolima.manager.finance.controllers.accounts;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import pt.flaviolima.manager.finance.controllers.accounts.request.CreateAccountRequest;
import pt.flaviolima.manager.finance.controllers.accounts.request.UpdateAccountRequest;
import pt.flaviolima.manager.finance.controllers.accounts.response.AccountDTO;
import pt.flaviolima.manager.finance.controllers.accounts.response.CreateAccountResponse;
import pt.flaviolima.manager.finance.controllers.accounts.response.GetAccountsResponse;
import pt.flaviolima.manager.finance.controllers.accounts.response.UpdateAccountResponse;
import pt.flaviolima.manager.finance.model.AccountsModel;
import pt.flaviolima.manager.finance.model.UserModel;
import pt.flaviolima.manager.finance.service.accounts.*;

import java.util.ArrayList;
import java.util.List;



@Controller
@RequestMapping("/accounts")
public class AccountsController {

    private final AccountsService accountsService;

    public AccountsController(AccountsService accountsService) {
        this.accountsService = accountsService;
    }

    // create accounts -
    @PostMapping("/")
    public ResponseEntity<CreateAccountResponse> createAccount(@Valid @RequestBody CreateAccountRequest createAccountRequest, Authentication authentication) {
        UserModel userModel = (UserModel) authentication.getPrincipal();
        AccountsModel accountsModel;
        try {
            accountsModel = accountsService.createAccount(
                    createAccountRequest.getTitle(),
                    createAccountRequest.getDescriptionAccount(),
                    createAccountRequest.getTypeAccountModelId(),
                    userModel);
        } catch (TitleAlreadyInUseException | TypeAccountNullException exception) {
            return ResponseEntity.status(HttpStatusCode.valueOf(409)).build();
        }
        if (accountsModel == null) {
            return ResponseEntity.status(HttpStatusCode.valueOf(409)).build();
        }
        AccountDTO account = new AccountDTO(
                accountsModel.getId(),
                accountsModel.getTitle(),
                accountsModel.getDescriptionAccount(),
                accountsModel.getTypeAccount(),
                accountsModel.getBalanceCents(),
                accountsModel.getCreatedAt(),
                accountsModel.getUpdatedAt()
        );
        CreateAccountResponse createAccountResponse = new CreateAccountResponse(account);
        return ResponseEntity.ok(createAccountResponse);
    }
    // update accounts
    @PutMapping("/")
    public ResponseEntity<UpdateAccountResponse> updateAccount(@Valid @RequestBody UpdateAccountRequest updateAccountRequest, Authentication authentication) {
        UserModel userModel = (UserModel) authentication.getPrincipal();
        if (userModel == null) {
            return ResponseEntity.status(HttpStatusCode.valueOf(400)).build();
        }
        try {
            AccountsModel accountsModel = accountsService.updateAccount(
                    updateAccountRequest.getId(),
                    updateAccountRequest.getTitle(),
                    updateAccountRequest.getDescriptionAccount(),
                    userModel
            );

            AccountDTO account = new AccountDTO(
                    accountsModel.getId(),
                    accountsModel.getTitle(),
                    accountsModel.getDescriptionAccount(),
                    accountsModel.getTypeAccount(),
                    accountsModel.getBalanceCents(),
                    accountsModel.getCreatedAt(),
                    accountsModel.getUpdatedAt()
            );

            UpdateAccountResponse updateAccountResponse = new UpdateAccountResponse(account);

            return ResponseEntity.ok(updateAccountResponse);
        } catch (AccountDoesNotBelongToUserException exception) {
            return ResponseEntity.status(HttpStatusCode.valueOf(403)).build();
        } catch (RequiredAccountFieldEmptyException exception) {
            return ResponseEntity.status(HttpStatusCode.valueOf(400)).build();
        }


    }


    //get accounts

    @GetMapping("/")
    public ResponseEntity<GetAccountsResponse> getAccount(Authentication authentication) {

        UserModel userModel = (UserModel) authentication.getPrincipal();
        List<AccountsModel> accountsModel = accountsService.getAccountsByUser(userModel);
        List<AccountDTO> accounts = new ArrayList<>();

        for(AccountsModel model : accountsModel) {
            AccountDTO account = new AccountDTO(
                    model.getId(),
                    model.getTitle(),
                    model.getDescriptionAccount(),
                    model.getTypeAccount(),
                    model.getBalanceCents(),
                    model.getCreatedAt(),
                    model.getUpdatedAt()
            );
            accounts.add(account);
        }

        GetAccountsResponse getAccountsResponse = new GetAccountsResponse(accounts);
        return ResponseEntity.ok(getAccountsResponse);
    }

    //delete accounts
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(Authentication authentication, @PathVariable("id") long accountsModelId) {
        UserModel userModel = (UserModel) authentication.getPrincipal();
       try {
           accountsService.deleteAccount(userModel, accountsModelId);
       } catch (AccountNotFoundException exception){
           return ResponseEntity.status(HttpStatusCode.valueOf(403)).build();
        }



        return ResponseEntity.noContent().build();
    }
}
