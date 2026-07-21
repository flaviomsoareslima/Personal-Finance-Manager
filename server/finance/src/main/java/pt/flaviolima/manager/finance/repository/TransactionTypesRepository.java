package pt.flaviolima.manager.finance.repository;

import org.springframework.data.repository.CrudRepository;
import pt.flaviolima.manager.finance.model.TransactionTypesModel;
import pt.flaviolima.manager.finance.model.UserModel;

public interface TransactionTypesRepository extends CrudRepository<TransactionTypesModel, Long> {

    TransactionTypesModel findById(long id);
    TransactionTypesModel findByTypeTransaction(String typeTransaction);
}
