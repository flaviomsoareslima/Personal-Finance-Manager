package pt.flaviolima.manager.finance.controllers.accounts.response;

import java.util.List;

public class GetAccountsResponse {

    private final List<AccountDTO> accounts;

    public GetAccountsResponse(List<AccountDTO> accounts) {
        this.accounts = accounts;
    }

    public List<AccountDTO> getAccount() {
        return accounts;
    }
}
