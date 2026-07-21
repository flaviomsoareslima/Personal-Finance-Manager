package pt.flaviolima.manager.finance.service.accounts;

import org.springframework.stereotype.Service;
import pt.flaviolima.manager.finance.model.AccountsModel;
import pt.flaviolima.manager.finance.model.TypeAccountModel;
import pt.flaviolima.manager.finance.model.UserModel;
import pt.flaviolima.manager.finance.repository.AccountsRepository;
import pt.flaviolima.manager.finance.repository.TypeAccountRepository;
import pt.flaviolima.manager.finance.repository.UserRepository;

import java.time.Instant;
import java.util.List;

@Service
public class AccountsService {

//    private final AccountsRepository accountsRepository;
    private final AccountsRepository accountsRepository;
    private final UserRepository userRepository;
    private final TypeAccountRepository typeAccountRepository;

    public AccountsService(AccountsRepository accountsRepository, UserRepository userRepository, TypeAccountRepository typeAccountRepository) {
        this.accountsRepository = accountsRepository;
        this.userRepository = userRepository;
        this.typeAccountRepository = typeAccountRepository;
    }

    public AccountsModel createAccount(
            String title,
            String descriptionAccount,
            long typeAccountModeId,
            UserModel userModel
    ) {
        AccountsModel accountsModel = accountsRepository.findByTitleAndUser(title, userModel);
        if (accountsModel != null) {
            throw new TitleAlreadyInUseException("Title already in use");
        }


        TypeAccountModel typeAccountModel = typeAccountRepository.findById(typeAccountModeId);

        if (typeAccountModel == null) {
            throw new TypeAccountNullException("TypeAccount cannot be null");
        }

        accountsModel = new AccountsModel();
        accountsModel.setTitle(title);
        accountsModel.setUser(userModel);
        accountsModel.setDescriptionAccount(descriptionAccount);
        accountsModel.setTypeAccount(typeAccountModel);
        accountsModel.setBalanceCents(0);
        accountsModel.setCreatedAt(Instant.now());
        return accountsRepository.save(accountsModel);


    }

    public AccountsModel updateAccount(long id, String title, String descriptionAccount, UserModel userModel) {

        long userId = userModel.getId();

        AccountsModel accountsModel = accountsRepository.findByUserIdAndId(userId, id);

        if (accountsModel == null) {
            throw new AccountDoesNotBelongToUserException("This account does not belong to the user");

        }
        if (title == null && descriptionAccount == null) {
            throw new RequiredAccountFieldEmptyException("Account title or description must not be empty");
        }
        if (title == null) {
            title = accountsModel.getTitle();
        }
        if (descriptionAccount == null) {
            descriptionAccount = accountsModel.getDescriptionAccount();
        }

        accountsModel.setTitle(title);
        accountsModel.setDescriptionAccount(descriptionAccount);
        accountsRepository.save(accountsModel);

        return accountsModel;
    }

    public List<AccountsModel> getAccountsByUser(UserModel userModel) {

        return accountsRepository.findAllByUser(userModel);
    }

    public void deleteAccount(UserModel userModel, long accountId) {

        AccountsModel accountsModel = getAccountByUserAndId(userModel, accountId);
        if (accountsModel == null) {
            throw new AccountNotFoundException("Account not found");
        }
        try {
            accountsRepository.delete(accountsModel);
        } catch (Exception e) {
            e.printStackTrace();
        }






    }

    public AccountsModel getAccountById(long accountsId) {
        return accountsRepository.findById(accountsId);
    }

    public AccountsModel getAccountByUserAndId(UserModel userModel, long accountId) {
        long userId = userModel.getId();
        return accountsRepository.findByUserIdAndId(userId, accountId);
    }
}
