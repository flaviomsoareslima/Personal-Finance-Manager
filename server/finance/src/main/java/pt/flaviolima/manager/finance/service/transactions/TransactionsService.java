package pt.flaviolima.manager.finance.service.transactions;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import pt.flaviolima.manager.finance.controllers.transactions.request.CreateTransactionRequest;

import pt.flaviolima.manager.finance.controllers.transactions.request.UpdateTransactionRequest;
import pt.flaviolima.manager.finance.model.*;
import pt.flaviolima.manager.finance.repository.AccountsRepository;
import pt.flaviolima.manager.finance.repository.CategoriesRepository;
import pt.flaviolima.manager.finance.repository.TransactionTypesRepository;
import pt.flaviolima.manager.finance.repository.TransactionsRepository;
import pt.flaviolima.manager.finance.service.categories.CategoryDoesNotBelongToUserException;
import pt.flaviolima.manager.finance.service.categories.CategoryNotFoundException;

import java.time.Instant;
import java.util.List;


@Service
public class TransactionsService {

    private final TransactionsRepository transactionsRepository;
    private final AccountsRepository accountsRepository;
    private final CategoriesRepository categoriesRepository;
    private final TransactionTypesRepository transactionTypesRepository;


    public TransactionsService(
            TransactionsRepository transactionsRepository,
            AccountsRepository accountsRepository,
            CategoriesRepository categoriesRepository,
            TransactionTypesRepository transactionTypesRepository
    ) {
        this.transactionsRepository = transactionsRepository;
        this.accountsRepository = accountsRepository;
        this.categoriesRepository = categoriesRepository;
        this.transactionTypesRepository = transactionTypesRepository;
    }

    @Transactional
    public TransactionsModel createTransaction(
            CreateTransactionRequest request,
            UserModel user
    ) {

        AccountsModel account = accountsRepository.findByUserIdAndId(
                user.getId(),
                request.getAccountId()
        );

        CategoriesModel category = categoriesRepository.findById(request.getCategoryId());
        List<CategoriesModel> categoryCheck = categoriesRepository.findByUserOrUserIsNull(user);
        TransactionTypesModel type = transactionTypesRepository.findById(request.getTransactionTypeId());

        if (!categoryCheck.contains(category)) {
            throw new CategoryDoesNotBelongToUserException("This category does not belong to the user");
        }

        if (account == null || category == null || type == null) {
            throw new InvalidAccountCategoryOrTypeException("Invalid account, category or transaction type");
        }

        if (request.getValueTransactionCents() <= 0) {
            throw new NegativeTransactionValueException("Transaction value must be positive");
        }

        applyBalance(account, type.getTypeTransaction(), request.getValueTransactionCents());


        TransactionsModel transaction = new TransactionsModel();
        transaction.setValueTransactionCents(request.getValueTransactionCents());
        transaction.setTransactionType(type);
        transaction.setOccurredAt(
                request.getOccurredAt() == null ? Instant.now() : request.getOccurredAt()
        );
        transaction.setCategory(category);
        transaction.setAccount(account);
        transaction.setUser(user);
        transaction.setTitle(request.getTitle());
        transaction.setTransactionDescription(request.getTransactionDescription());

        accountsRepository.save(account);
        return transactionsRepository.save(transaction);
    }

    public List<TransactionsModel> getTransactions(UserModel userModel) {
        return transactionsRepository.findAllByUserOrderByCreatedAtDesc(userModel);
    }

    public List<TransactionsModel> getTransactionsByPeriod(
            UserModel user,
            Instant startDate,
            Instant endDate
    ) {
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date must not be after end date");
        }

        return transactionsRepository
                .findAllByUserAndOccurredAtBetweenOrderByOccurredAtDesc(user, startDate, endDate);
    }

    public TransactionsModel getTransaction(UserModel userModel, long transactionId) {

        TransactionsModel transactionsModel = transactionsRepository.findByUserAndId(userModel, transactionId);

        if (transactionsModel == null) {
            throw new TransactionNotFoundException("Transaction does not exist");
        }
        return transactionsModel;
    }

    @Transactional
    public TransactionsModel updateTransaction(UserModel userModel, UpdateTransactionRequest updateTransactionRequest) {

        TransactionsModel transactionsModel = transactionsRepository.findByUserAndId(userModel, updateTransactionRequest.getId());


        if (transactionsModel == null) {
            throw new TransactionNotFoundException("Transaction does not exist");
        }

        reverseBalance(transactionsModel);
        Long transactionCents = updateTransactionRequest.getValueTransactionCents();
        if (transactionCents != null) {
            long cents = transactionCents;
            transactionsModel.setValueTransactionCents(cents);
        }


        if (updateTransactionRequest.getTransactionType() != null) {
            TransactionTypesModel transactionTypesModel = transactionTypesRepository.findByTypeTransaction(updateTransactionRequest.getTransactionType());
            if (transactionTypesModel == null) {
                throw new NonExistingTransactionTypeException("Transaction type does not exist");
            }
            transactionsModel.setTransactionType(transactionTypesModel);
        }

        transactionsModel.setUpdatedAt(Instant.now());

        Instant occurredAt = updateTransactionRequest.getOccurredAt();
        if (occurredAt != null) {
            transactionsModel.setOccurredAt(occurredAt);
        }


        if (updateTransactionRequest.getCategoryId() > 0) {

            CategoriesModel category = categoriesRepository.findById(updateTransactionRequest.getCategoryId());
            List<CategoriesModel> categoryCheck = categoriesRepository.findByUserOrUserIsNull(userModel);

            if (category == null) {
                throw new CategoryNotFoundException("Category does not exist or does not belong to user");

            }

            if (!categoryCheck.contains(category)) {
                throw new CategoryDoesNotBelongToUserException("This category does not belong to the user");
            }



            transactionsModel.setCategory(category);
        }

        String title = updateTransactionRequest.getTitle();
        if (title != null) {
            transactionsModel.setTitle(title);
        }



        String description = updateTransactionRequest.getTransactionDescription();
        if (description != null) {
            transactionsModel.setTransactionDescription(description);
        }

        applyBalance(transactionsModel);

        transactionsRepository.save(transactionsModel);



        return transactionsModel;
    }


    @Transactional
    public void deleteTransaction(UserModel userModel, long transactionModelId) {

            TransactionsModel transactionsModel = transactionsRepository.findByUserAndId(userModel, transactionModelId);
        if (transactionsModel == null) {
            throw new TransactionNotFoundException("Transaction not found");
        }

        reverseBalance(transactionsModel);
        transactionsRepository.delete(transactionsModel);
    }

    private void reverseBalance(TransactionsModel transactionModel) {
        AccountsModel accountModel = transactionModel.getAccount();
        long amount = transactionModel.getValueTransactionCents();

        reverseBalance(accountModel, transactionModel.getTransactionType().getTypeTransaction(), amount);

        accountsRepository.save(accountModel);
    }

    private void applyBalance(TransactionsModel transactionModel) {
        AccountsModel accountModel = transactionModel.getAccount();
        long amount = transactionModel.getValueTransactionCents();

        applyBalance(accountModel, transactionModel.getTransactionType().getTypeTransaction(), amount);
        accountsRepository.save(accountModel);
    }

    private void applyBalance(AccountsModel account, TransactionType type, long amount) {
        switch (type) {
            case INCOME -> account.setBalanceCents(account.getBalanceCents() + amount);
            case EXPENSE -> account.setBalanceCents(account.getBalanceCents() - amount);
        }
    }

    private void reverseBalance(AccountsModel account, TransactionType type, long amount) {
        switch (type) {
            case INCOME -> account.setBalanceCents(account.getBalanceCents() - amount);
            case EXPENSE -> account.setBalanceCents(account.getBalanceCents() + amount);
        }
    }

    public Page<TransactionsModel> getFilteredTransactions(
            UserModel user,
            Long accountId,
            Long categoryId,
            TransactionType type,
            Instant startDate,
            Instant endDate,
            String search,
            Pageable pageable
    ) {
        if (startDate != null && endDate != null && startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date must not be after end date");
        }

        return transactionsRepository.findFilteredTransactions(
                user, accountId, categoryId, type,
                startDate, endDate, search, pageable
        );
    }
}
