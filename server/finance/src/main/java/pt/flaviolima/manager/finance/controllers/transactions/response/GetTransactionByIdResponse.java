package pt.flaviolima.manager.finance.controllers.transactions.response;

public class GetTransactionByIdResponse {

    private final TransactionsDTO transactionsDTO;

    public GetTransactionByIdResponse(TransactionsDTO transactionsDTO) {
        this.transactionsDTO = transactionsDTO;
    }

    public TransactionsDTO getTransactionsDTO() {
        return transactionsDTO;
    }
}
