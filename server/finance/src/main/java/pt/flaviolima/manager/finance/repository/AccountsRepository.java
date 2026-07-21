package pt.flaviolima.manager.finance.repository;

import org.springframework.data.repository.CrudRepository;
import pt.flaviolima.manager.finance.model.AccountsModel;
import pt.flaviolima.manager.finance.model.UserModel;

import java.util.List;

public interface AccountsRepository extends CrudRepository<AccountsModel, Long> {

    AccountsModel findById(long id);
    AccountsModel findByTitle(String title);
    List<AccountsModel> findAllByUser(UserModel user);
    AccountsModel findByTitleAndUser(String title, UserModel userModel);
    AccountsModel findByUserIdAndId(long userId, long accountId);
}
