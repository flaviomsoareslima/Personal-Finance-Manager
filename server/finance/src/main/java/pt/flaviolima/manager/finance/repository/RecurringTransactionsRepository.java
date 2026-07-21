package pt.flaviolima.manager.finance.repository;

import org.springframework.data.repository.CrudRepository;
import pt.flaviolima.manager.finance.model.RecurringTransactionsModel;
import pt.flaviolima.manager.finance.model.UserModel;

public interface RecurringTransactionsRepository extends CrudRepository<RecurringTransactionsModel, Long> {

    RecurringTransactionsModel findById(long id);
}
