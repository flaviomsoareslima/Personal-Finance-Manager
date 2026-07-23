package pt.flaviolima.manager.finance.repository;

import org.springframework.data.repository.CrudRepository;
import pt.flaviolima.manager.finance.model.RecurringTransactionsModel;

import java.time.Instant;
import java.util.List;

public interface RecurringTransactionsRepository extends CrudRepository<RecurringTransactionsModel, Long> {

    RecurringTransactionsModel findById(long id);

    List<RecurringTransactionsModel> findAllByActiveTrueAndNextRunAtLessThanEqual(Instant dueAt);
}
