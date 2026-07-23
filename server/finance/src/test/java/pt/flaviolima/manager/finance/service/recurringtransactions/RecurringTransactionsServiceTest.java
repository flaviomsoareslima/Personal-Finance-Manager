package pt.flaviolima.manager.finance.service.recurringtransactions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pt.flaviolima.manager.finance.model.AccountsModel;
import pt.flaviolima.manager.finance.model.CategoriesModel;
import pt.flaviolima.manager.finance.model.RecurringTransactionsModel;
import pt.flaviolima.manager.finance.model.RecurringUnit;
import pt.flaviolima.manager.finance.model.RecurringUnitsModel;
import pt.flaviolima.manager.finance.model.TransactionType;
import pt.flaviolima.manager.finance.model.TransactionTypesModel;
import pt.flaviolima.manager.finance.model.UserModel;
import pt.flaviolima.manager.finance.repository.AccountsRepository;
import pt.flaviolima.manager.finance.repository.CategoriesRepository;
import pt.flaviolima.manager.finance.repository.RecurringTransactionsRepository;
import pt.flaviolima.manager.finance.repository.RecurringUnitsRepository;
import pt.flaviolima.manager.finance.repository.TransactionTypesRepository;
import pt.flaviolima.manager.finance.repository.TransactionsRepository;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RecurringTransactionsServiceTest {

    @Mock
    private RecurringTransactionsRepository recurringTransactionsRepository;

    @Mock
    private RecurringUnitsRepository recurringUnitsRepository;

    @Mock
    private TransactionsRepository transactionsRepository;

    @Mock
    private AccountsRepository accountsRepository;

    @Mock
    private CategoriesRepository categoriesRepository;

    @Mock
    private TransactionTypesRepository transactionTypesRepository;

    @InjectMocks
    private RecurringTransactionsService recurringTransactionsService;

    @Test
    void createsMissedExpenseEntriesAndUpdatesTheAccountBalance() {
        Instant firstRunAt = Instant.parse("2026-07-20T09:00:00Z");
        Instant now = Instant.parse("2026-07-21T09:00:00Z");

        AccountsModel account = new AccountsModel();
        account.setBalanceCents(10_000L);

        RecurringTransactionsModel recurringTransaction = new RecurringTransactionsModel();
        recurringTransaction.setValueTransactionCents(2_500L);
        recurringTransaction.setTransactionType(new TransactionTypesModel(1L, TransactionType.EXPENSE));
        recurringTransaction.setCategory(new CategoriesModel());
        recurringTransaction.setTitle("Rent");
        recurringTransaction.setDescriptionRecurringTransaction("Monthly rent");
        recurringTransaction.setUser(new UserModel());
        recurringTransaction.setRecurringUnit(new RecurringUnitsModel(RecurringUnit.DAILY));
        recurringTransaction.setAccount(account);
        recurringTransaction.setNextRunAt(firstRunAt);
        recurringTransaction.setActive(true);

        when(recurringTransactionsRepository.findAllByActiveTrueAndNextRunAtLessThanEqual(now))
                .thenReturn(List.of(recurringTransaction));

        int createdTransactions = recurringTransactionsService.processDueTransactions(now);

        assertEquals(2, createdTransactions);
        assertEquals(5_000L, account.getBalanceCents());
        assertEquals(Instant.parse("2026-07-22T09:00:00Z"), recurringTransaction.getNextRunAt());
        verify(transactionsRepository, times(2)).save(any());
        verify(accountsRepository).save(account);
        verify(recurringTransactionsRepository).save(recurringTransaction);
    }

    @Test
    void advancesMonthlySchedulesUsingCalendarMonths() {
        Instant januaryThirtyFirst = Instant.parse("2026-01-31T09:00:00Z");

        assertEquals(
                Instant.parse("2026-02-28T09:00:00Z"),
                RecurringUnit.MONTHLY.nextOccurrence(januaryThirtyFirst)
        );
    }
}
