package pt.flaviolima.manager.finance.service.transactions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pt.flaviolima.manager.finance.controllers.transactions.request.CreateTransactionRequest;
import pt.flaviolima.manager.finance.controllers.transactions.request.UpdateTransactionRequest;
import pt.flaviolima.manager.finance.model.AccountsModel;
import pt.flaviolima.manager.finance.model.CategoriesModel;
import pt.flaviolima.manager.finance.model.TransactionType;
import pt.flaviolima.manager.finance.model.TransactionTypesModel;
import pt.flaviolima.manager.finance.model.TransactionsModel;
import pt.flaviolima.manager.finance.model.UserModel;
import pt.flaviolima.manager.finance.repository.AccountsRepository;
import pt.flaviolima.manager.finance.repository.CategoriesRepository;
import pt.flaviolima.manager.finance.repository.TransactionTypesRepository;
import pt.flaviolima.manager.finance.repository.TransactionsRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransactionsServiceTest {

    @Mock
    private TransactionsRepository transactionsRepository;

    @Mock
    private AccountsRepository accountsRepository;

    @Mock
    private CategoriesRepository categoriesRepository;

    @Mock
    private TransactionTypesRepository transactionTypesRepository;

    @InjectMocks
    private TransactionsService transactionsService;

    @Test
    void keepsAccountBalanceCorrectThroughTransactionLifecycle() {
        UserModel user = new UserModel();
        user.setId(1L);

        AccountsModel account = new AccountsModel();
        account.setId(10L);
        account.setBalanceCents(10_000L);

        CategoriesModel category = new CategoriesModel();
        category.setId(5L);

        TransactionTypesModel expense = new TransactionTypesModel(1L, TransactionType.EXPENSE);
        TransactionTypesModel income = new TransactionTypesModel(2L, TransactionType.INCOME);

        when(accountsRepository.findByUserIdAndId(1L, 10L)).thenReturn(account);
        when(categoriesRepository.findById(5L)).thenReturn(category);
        when(categoriesRepository.findByUserOrUserIsNull(user)).thenReturn(List.of(category));
        when(transactionTypesRepository.findById(1L)).thenReturn(expense);
        when(transactionTypesRepository.findByTypeTransaction(TransactionType.INCOME))
                .thenReturn(income);
        when(transactionsRepository.save(any(TransactionsModel.class))).thenAnswer(invocation -> {
            TransactionsModel transaction = invocation.getArgument(0);
            transaction.setId(1L);
            return transaction;
        });

        TransactionsModel transaction = transactionsService.createTransaction(
                new CreateTransactionRequest(2_500L, 1L, 5L, 10L, "Groceries", "Weekly shop"),
                user
        );

        assertEquals(7_500L, account.getBalanceCents());

        when(transactionsRepository.findByUserAndId(user, 1L)).thenReturn(transaction);

        transactionsService.updateTransaction(
                user,
                new UpdateTransactionRequest(1L, 3_000L, null, null, 0L, null, null)
        );

        assertEquals(7_000L, account.getBalanceCents());

        transactionsService.updateTransaction(
                user,
                new UpdateTransactionRequest(1L, null, TransactionType.INCOME, null, 0L, null, null)
        );

        assertEquals(13_000L, account.getBalanceCents());

        transactionsService.deleteTransaction(user, 1L);

        assertEquals(10_000L, account.getBalanceCents());
        verify(transactionsRepository).delete(transaction);
    }
}
