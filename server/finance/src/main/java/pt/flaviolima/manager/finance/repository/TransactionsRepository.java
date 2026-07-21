package pt.flaviolima.manager.finance.repository;

import org.springframework.data.repository.CrudRepository;
import pt.flaviolima.manager.finance.model.TransactionsModel;
import pt.flaviolima.manager.finance.model.UserModel;

import java.util.List;

public interface TransactionsRepository extends CrudRepository<TransactionsModel, Long> {

    TransactionsModel findById(long id);

    List<TransactionsModel> findAllByUserOrderByCreatedAtDesc(UserModel user);

    TransactionsModel findByUserAndId(UserModel userModel, long transactionId);
}
