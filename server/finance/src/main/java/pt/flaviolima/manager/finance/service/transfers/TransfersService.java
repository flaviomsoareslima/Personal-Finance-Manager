package pt.flaviolima.manager.finance.service.transfers;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import pt.flaviolima.manager.finance.model.AccountsModel;
import pt.flaviolima.manager.finance.model.UserModel;
import pt.flaviolima.manager.finance.repository.AccountsRepository;
import pt.flaviolima.manager.finance.service.accounts.AccountDoesNotBelongToUserException;

@Service
public class TransfersService {

    private final AccountsRepository accountsRepository;

    public TransfersService(AccountsRepository accountsRepository) {
        this.accountsRepository = accountsRepository;
    }

    @Transactional
    public TransferResult transfer(
            UserModel user,
            long sourceAccountId,
            long destinationAccountId,
            long amountCents
    ) {
        if (sourceAccountId == destinationAccountId) {
            throw new IllegalArgumentException("Source and destination accounts must be different");
        }

        if (amountCents <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }

        AccountsModel sourceAccount = findUserAccount(user, sourceAccountId, "Source");
        AccountsModel destinationAccount = findUserAccount(user, destinationAccountId, "Destination");

        sourceAccount.setBalanceCents(sourceAccount.getBalanceCents() - amountCents);
        destinationAccount.setBalanceCents(destinationAccount.getBalanceCents() + amountCents);

        accountsRepository.save(sourceAccount);
        accountsRepository.save(destinationAccount);

        return new TransferResult(
                sourceAccount.getId(),
                destinationAccount.getId(),
                amountCents,
                sourceAccount.getBalanceCents(),
                destinationAccount.getBalanceCents()
        );
    }

    private AccountsModel findUserAccount(UserModel user, long accountId, String accountRole) {
        AccountsModel account = accountsRepository.findByUserIdAndId(user.getId(), accountId);
        if (account == null) {
            throw new AccountDoesNotBelongToUserException(
                    accountRole + " account does not belong to the user"
            );
        }
        return account;
    }
}
