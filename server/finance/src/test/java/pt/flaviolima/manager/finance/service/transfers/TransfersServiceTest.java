package pt.flaviolima.manager.finance.service.transfers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pt.flaviolima.manager.finance.model.AccountsModel;
import pt.flaviolima.manager.finance.model.UserModel;
import pt.flaviolima.manager.finance.repository.AccountsRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransfersServiceTest {

    @Mock
    private AccountsRepository accountsRepository;

    @InjectMocks
    private TransfersService transfersService;

    @Test
    void debitsSourceAndCreditsDestination() {
        UserModel user = new UserModel();
        user.setId(1L);

        AccountsModel source = account(10L, 10_000L);
        AccountsModel destination = account(11L, 2_000L);
        when(accountsRepository.findByUserIdAndId(1L, 10L)).thenReturn(source);
        when(accountsRepository.findByUserIdAndId(1L, 11L)).thenReturn(destination);

        TransferResult result = transfersService.transfer(user, 10L, 11L, 2_500L);

        assertEquals(7_500L, source.getBalanceCents());
        assertEquals(4_500L, destination.getBalanceCents());
        assertEquals(7_500L, result.sourceBalanceCents());
        assertEquals(4_500L, result.destinationBalanceCents());
        verify(accountsRepository).save(source);
        verify(accountsRepository).save(destination);
    }

    @Test
    void rejectsTransferToTheSameAccountWithoutChangingBalances() {
        UserModel user = new UserModel();
        user.setId(1L);

        assertThrows(IllegalArgumentException.class,
                () -> transfersService.transfer(user, 10L, 10L, 2_500L));

        verify(accountsRepository, never()).save(any(AccountsModel.class));
    }

    private AccountsModel account(long id, long balanceCents) {
        AccountsModel account = new AccountsModel();
        account.setId(id);
        account.setBalanceCents(balanceCents);
        return account;
    }
}
