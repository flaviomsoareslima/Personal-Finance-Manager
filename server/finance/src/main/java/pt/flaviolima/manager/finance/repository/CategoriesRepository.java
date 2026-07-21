package pt.flaviolima.manager.finance.repository;

import org.springframework.data.repository.CrudRepository;
import pt.flaviolima.manager.finance.model.CategoriesModel;
import pt.flaviolima.manager.finance.model.UserModel;

import java.util.List;

public interface CategoriesRepository extends CrudRepository<CategoriesModel, Long> {

    CategoriesModel findById(long id);
    CategoriesModel findByTypeCategoryAndUser(String typeCategory, UserModel userModel);
    List<CategoriesModel> findByUserOrUserIsNullList(UserModel user);
    CategoriesModel findByUserAndId(UserModel userModel, long categoriesId);

}
