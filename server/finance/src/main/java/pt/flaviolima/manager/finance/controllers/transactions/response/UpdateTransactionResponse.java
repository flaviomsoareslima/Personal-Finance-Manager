package pt.flaviolima.manager.finance.controllers.transactions.response;

import java.util.List;

public class UpdateTransactionResponse {

    private final TransactionsDTO transactionsDTO;

    public UpdateTransactionResponse(TransactionsDTO transactionsDTO) {
        this.transactionsDTO = transactionsDTO;
    }

    public TransactionsDTO getTransactionsDTO() {
        return transactionsDTO;
    }
}
