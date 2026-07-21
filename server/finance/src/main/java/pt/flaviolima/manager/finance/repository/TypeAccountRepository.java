package pt.flaviolima.manager.finance.repository;

import org.springframework.data.repository.CrudRepository;
import pt.flaviolima.manager.finance.model.TypeAccountModel;
import pt.flaviolima.manager.finance.model.UserModel;

public interface TypeAccountRepository extends CrudRepository<TypeAccountModel, Long> {

    TypeAccountModel findById(long id);
}
