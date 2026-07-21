package pt.flaviolima.manager.finance.controllers.accounts.response;

public class CreateAccountResponse {

    private final AccountDTO account;

    public CreateAccountResponse(AccountDTO account) {
        this.account = account;
    }

    public AccountDTO getAccount() {
        return account;
    }
}
