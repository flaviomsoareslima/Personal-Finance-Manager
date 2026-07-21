package pt.flaviolima.manager.finance.repository;

import org.springframework.data.repository.CrudRepository;
import pt.flaviolima.manager.finance.model.RefreshTokenModel;


public interface RefreshTokenRepository extends CrudRepository<RefreshTokenModel, Long> {

    RefreshTokenModel findTokenByToken(String token);
}
