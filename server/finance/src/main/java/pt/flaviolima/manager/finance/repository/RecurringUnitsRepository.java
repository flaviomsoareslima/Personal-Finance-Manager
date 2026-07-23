package pt.flaviolima.manager.finance.repository;

import org.springframework.data.repository.CrudRepository;
import pt.flaviolima.manager.finance.model.RecurringUnit;
import pt.flaviolima.manager.finance.model.RecurringUnitsModel;

public interface RecurringUnitsRepository extends CrudRepository<RecurringUnitsModel, Long> {

    RecurringUnitsModel findByTypeRecurringUnit(RecurringUnit typeRecurringUnit);
}
