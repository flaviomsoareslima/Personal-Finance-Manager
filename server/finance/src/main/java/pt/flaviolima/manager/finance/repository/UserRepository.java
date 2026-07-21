package pt.flaviolima.manager.finance.repository;

import org.springframework.data.repository.CrudRepository;
import pt.flaviolima.manager.finance.model.UserModel;

public interface UserRepository extends CrudRepository<UserModel, Long> {


    UserModel findById(long id);
    UserModel findByEmail(String email);
    UserModel findByUsername(String username);

}




