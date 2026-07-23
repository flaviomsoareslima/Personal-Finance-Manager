package pt.flaviolima.manager.finance.repository;

import org.springframework.data.repository.CrudRepository;
import pt.flaviolima.manager.finance.model.TransactionType;
import pt.flaviolima.manager.finance.model.TransactionTypesModel;

public interface TransactionTypesRepository extends CrudRepository<TransactionTypesModel, Long> {

    TransactionTypesModel findById(long id);
    TransactionTypesModel findByTypeTransaction(TransactionType typeTransaction);
}
