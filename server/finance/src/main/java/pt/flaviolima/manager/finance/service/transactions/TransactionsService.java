package pt.flaviolima.manager.finance.service.transactions;

import jakarta.transaction.Transactional;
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
        List<CategoriesModel> categoryCheck = categoriesRepository.findByUserOrUserIsNullList(user);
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

        String typeName = type.getTypeTransaction();

        if ("INCOME".equals(typeName)) {
            account.setBalanceCents(account.getBalanceCents() + request.getValueTransactionCents());

        } else if ("EXPENSE".equals(typeName)) {
            account.setBalanceCents(account.getBalanceCents() - request.getValueTransactionCents());
        } else {
            throw new NoIncomeNorExpenseSelectedException("Transaction type must be INCOME or EXPENSE");
        }


        TransactionsModel transaction = new TransactionsModel();
        transaction.setValueTransactionCents(request.getValueTransactionCents());
        transaction.setTransactionType(type);
        transaction.setCreatedAt(Instant.now());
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


        if (updateTransactionRequest.getCategory() != null) {

            CategoriesModel categoriesModel = categoriesRepository.findByTypeCategoryAndUser(updateTransactionRequest.getCategory(), userModel);
            if (categoriesModel == null) {
                throw new CategoryNotFoundException("Category does not exist or does not belong to user");

            }
            transactionsModel.setCategory(categoriesModel);
        }
        //title
        String title = updateTransactionRequest.getTitle();
        if (title != null) {
            transactionsModel.setTitle(title);
        }

        //transactionDescription

        String description = updateTransactionRequest.getTransactionDescription();
        if (description != null) {
            transactionsModel.setTransactionDescription(description);
        }

        applyBalance(transactionsModel);

        transactionsRepository.save(transactionsModel);



        return transactionsModel;
    }

    //delete
    @Transactional
    public void deleteTransaction(UserModel userModel, long transactionModelId) {

            TransactionsModel transactionsModel = transactionsRepository.findByUserAndId(userModel, transactionModelId);
        if (transactionsModel == null) {
            throw new TransactionNotFoundException("Transaction not found");
        }
        transactionsRepository.delete(transactionsModel);
    }

    private void reverseBalance(TransactionsModel transactionModel) {
        AccountsModel accountModel = transactionModel.getAccount();
        long amount = transactionModel.getValueTransactionCents();

        if ("INCOME".equals(transactionModel.getTransactionType().getTypeTransaction())) {
            accountModel.setBalanceCents(accountModel.getBalanceCents() - amount);
        } else {
            accountModel.setBalanceCents(accountModel.getBalanceCents() + amount);
        }

        accountsRepository.save(accountModel);
    }

    private void applyBalance(TransactionsModel transactionModel) {
        AccountsModel accountModel = transactionModel.getAccount();
        long amount = transactionModel.getValueTransactionCents();

        if ("INCOME".equals(transactionModel.getTransactionType().getTypeTransaction())) {
            accountModel.setBalanceCents(accountModel.getBalanceCents() + amount);
        } else {
            accountModel.setBalanceCents(accountModel.getBalanceCents() - amount);
        }
        accountsRepository.save(accountModel);
    }
}
