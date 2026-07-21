package pt.flaviolima.manager.finance.controllers.transactions.response;

public class CreateTransactionResponse {

    private final TransactionsDTO transactionsDTO;



    public CreateTransactionResponse(TransactionsDTO transactionsDTO) {
        this.transactionsDTO = transactionsDTO;
    }

    public TransactionsDTO getTransactionsDTO() {
        return transactionsDTO;
    }
}
