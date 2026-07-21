package pt.flaviolima.manager.finance.controllers.accounts.response;

import java.util.List;

public class UpdateAccountResponse {

    private final AccountDTO account;

    public UpdateAccountResponse(AccountDTO account) {
        this.account = account;
    }

    public AccountDTO getAccount() {
        return account;
    }
}
