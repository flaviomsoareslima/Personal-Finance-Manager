package pt.flaviolima.manager.finance.controllers.transactions.response;

import java.util.List;

public class GetTransactionResponse {

    private final List<TransactionsDTO> transactionsDTO;

    public GetTransactionResponse(List<TransactionsDTO> transactionsDTO) {
        this.transactionsDTO = transactionsDTO;
    }

    public List<TransactionsDTO> getTransactionsDTO() {
        return transactionsDTO;
    }
}
