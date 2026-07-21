package pt.flaviolima.manager.finance.repository;

import org.springframework.data.repository.CrudRepository;
import pt.flaviolima.manager.finance.model.RecurringUnitsModel;
import pt.flaviolima.manager.finance.model.UserModel;

public interface RecurringUnitsRepository extends CrudRepository<RecurringUnitsModel, Long> {

    RecurringUnitsModel findById(long id);
}
