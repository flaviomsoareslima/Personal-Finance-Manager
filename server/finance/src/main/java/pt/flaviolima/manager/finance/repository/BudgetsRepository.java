package pt.flaviolima.manager.finance.repository;

import org.apache.catalina.User;
import org.springframework.data.repository.CrudRepository;
import pt.flaviolima.manager.finance.model.BudgetsModel;
import pt.flaviolima.manager.finance.model.UserModel;

import java.util.List;

public interface BudgetsRepository extends CrudRepository<BudgetsModel, Long> {

    BudgetsModel findById(long id);
    BudgetsModel findByTitle(String title);
    BudgetsModel findByTitleAndUser(String title, UserModel userModel);
    BudgetsModel findByUserAndId(UserModel userModel, long budgetsId);
    List<BudgetsModel> findByUser(UserModel userModel);
}
