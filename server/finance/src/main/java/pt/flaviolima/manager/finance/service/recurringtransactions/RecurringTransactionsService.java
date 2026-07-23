package pt.flaviolima.manager.finance.service.recurringtransactions;

import jakarta.transaction.Transactional;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import pt.flaviolima.manager.finance.controllers.recurringtransactions.request.CreateRecurringTransactionRequest;
import pt.flaviolima.manager.finance.model.AccountsModel;
import pt.flaviolima.manager.finance.model.CategoriesModel;
import pt.flaviolima.manager.finance.model.RecurringTransactionsModel;
import pt.flaviolima.manager.finance.model.RecurringUnitsModel;
import pt.flaviolima.manager.finance.model.TransactionType;
import pt.flaviolima.manager.finance.model.TransactionTypesModel;
import pt.flaviolima.manager.finance.model.TransactionsModel;
import pt.flaviolima.manager.finance.model.UserModel;
import pt.flaviolima.manager.finance.repository.AccountsRepository;
import pt.flaviolima.manager.finance.repository.CategoriesRepository;
import pt.flaviolima.manager.finance.repository.RecurringTransactionsRepository;
import pt.flaviolima.manager.finance.repository.RecurringUnitsRepository;
import pt.flaviolima.manager.finance.repository.TransactionTypesRepository;
import pt.flaviolima.manager.finance.repository.TransactionsRepository;
import pt.flaviolima.manager.finance.service.accounts.AccountDoesNotBelongToUserException;
import pt.flaviolima.manager.finance.service.categories.CategoryDoesNotBelongToUserException;
import pt.flaviolima.manager.finance.service.categories.CategoryNotFoundException;
import pt.flaviolima.manager.finance.service.transactions.InvalidAccountCategoryOrTypeException;

import java.time.Instant;
import java.util.List;

@Service
public class RecurringTransactionsService {

    private final RecurringTransactionsRepository recurringTransactionsRepository;
    private final RecurringUnitsRepository recurringUnitsRepository;
    private final TransactionsRepository transactionsRepository;
    private final AccountsRepository accountsRepository;
    private final CategoriesRepository categoriesRepository;
    private final TransactionTypesRepository transactionTypesRepository;

    public RecurringTransactionsService(
            RecurringTransactionsRepository recurringTransactionsRepository,
            RecurringUnitsRepository recurringUnitsRepository,
            TransactionsRepository transactionsRepository,
            AccountsRepository accountsRepository,
            CategoriesRepository categoriesRepository,
            TransactionTypesRepository transactionTypesRepository
    ) {
        this.recurringTransactionsRepository = recurringTransactionsRepository;
        this.recurringUnitsRepository = recurringUnitsRepository;
        this.transactionsRepository = transactionsRepository;
        this.accountsRepository = accountsRepository;
        this.categoriesRepository = categoriesRepository;
        this.transactionTypesRepository = transactionTypesRepository;
    }

    @Transactional
    public RecurringTransactionsModel createRecurringTransaction(
            CreateRecurringTransactionRequest request,
            UserModel user
    ) {
        AccountsModel account = accountsRepository.findByUserIdAndId(user.getId(), request.getAccountId());
        if (account == null) {
            throw new AccountDoesNotBelongToUserException("This account does not belong to the user");
        }

        CategoriesModel category = categoriesRepository.findById(request.getCategoryId());
        if (category == null) {
            throw new CategoryNotFoundException("Category does not exist");
        }
        if (!categoriesRepository.findByUserOrUserIsNull(user).contains(category)) {
            throw new CategoryDoesNotBelongToUserException("This category does not belong to the user");
        }

        TransactionTypesModel transactionType = transactionTypesRepository.findById(request.getTransactionTypeId());
        if (transactionType == null) {
            throw new InvalidAccountCategoryOrTypeException("Invalid transaction type");
        }

        RecurringUnitsModel recurringUnit = recurringUnitsRepository
                .findByTypeRecurringUnit(request.getRecurringUnit());
        if (recurringUnit == null) {
            recurringUnit = recurringUnitsRepository.save(new RecurringUnitsModel(request.getRecurringUnit()));
        }

        RecurringTransactionsModel recurringTransaction = new RecurringTransactionsModel();
        recurringTransaction.setValueTransactionCents(request.getValueTransactionCents());
        recurringTransaction.setTransactionType(transactionType);
        recurringTransaction.setCategory(category);
        recurringTransaction.setTitle(request.getTitle());
        recurringTransaction.setDescriptionRecurringTransaction(request.getDescription());
        recurringTransaction.setUser(user);
        recurringTransaction.setRecurringUnit(recurringUnit);
        recurringTransaction.setAccount(account);
        recurringTransaction.setNextRunAt(request.getFirstRunAt());
        recurringTransaction.setActive(true);

        return recurringTransactionsRepository.save(recurringTransaction);
    }

    @Scheduled(fixedDelay = 60_000)
    @Transactional
    public void processDueTransactions() {
        processDueTransactions(Instant.now());
    }

    @Transactional
    public int processDueTransactions(Instant now) {
        List<RecurringTransactionsModel> dueTransactions = recurringTransactionsRepository
                .findAllByActiveTrueAndNextRunAtLessThanEqual(now);

        int createdTransactions = 0;
        for (RecurringTransactionsModel recurringTransaction : dueTransactions) {
            while (!recurringTransaction.getNextRunAt().isAfter(now)) {
                createTransaction(recurringTransaction, recurringTransaction.getNextRunAt());
                recurringTransaction.setNextRunAt(
                        recurringTransaction.getRecurringUnit().getTypeRecurringUnit()
                                .nextOccurrence(recurringTransaction.getNextRunAt())
                );
                createdTransactions++;
            }

            accountsRepository.save(recurringTransaction.getAccount());
            recurringTransactionsRepository.save(recurringTransaction);
        }

        return createdTransactions;
    }

    private void createTransaction(RecurringTransactionsModel recurringTransaction, Instant occurredAt) {
        TransactionsModel transaction = new TransactionsModel();
        transaction.setValueTransactionCents(recurringTransaction.getValueTransactionCents());
        transaction.setTransactionType(recurringTransaction.getTransactionType());
        transaction.setOccurredAt(occurredAt);
        transaction.setCategory(recurringTransaction.getCategory());
        transaction.setTitle(recurringTransaction.getTitle());
        transaction.setUser(recurringTransaction.getUser());
        transaction.setAccount(recurringTransaction.getAccount());
        transaction.setTransactionDescription(recurringTransaction.getDescriptionRecurringTransaction());

        applyBalance(recurringTransaction.getAccount(), recurringTransaction.getTransactionType().getTypeTransaction(),
                recurringTransaction.getValueTransactionCents());
        transactionsRepository.save(transaction);
    }

    private void applyBalance(AccountsModel account, TransactionType type, long amountCents) {
        switch (type) {
            case INCOME -> account.setBalanceCents(account.getBalanceCents() + amountCents);
            case EXPENSE -> account.setBalanceCents(account.getBalanceCents() - amountCents);
        }
    }
}
