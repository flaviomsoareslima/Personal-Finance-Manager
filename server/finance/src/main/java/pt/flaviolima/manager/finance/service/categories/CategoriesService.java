package pt.flaviolima.manager.finance.service.categories;

import org.springframework.stereotype.Service;
import pt.flaviolima.manager.finance.model.CategoriesModel;
import pt.flaviolima.manager.finance.model.UserModel;
import pt.flaviolima.manager.finance.repository.CategoriesRepository;

import java.time.Instant;
import java.util.List;

@Service
public class CategoriesService {

    private final CategoriesRepository categoriesRepository;

    public CategoriesService(CategoriesRepository categoriesRepository) {
        this.categoriesRepository = categoriesRepository;
    }

    public CategoriesModel createCategory(String typeCategory, UserModel userModel) {

        CategoriesModel categoriesModel = categoriesRepository.findByTypeCategoryAndUser(typeCategory, userModel);

        if (categoriesModel != null) {
            throw new CategoryAlreadyExistsException("This category already exists");
        }
        categoriesModel = categoriesRepository.findByTypeCategoryAndUser(typeCategory, null);

        if (categoriesModel != null) {
            throw new CategoryAlreadyExistsException("This category already exists");
        }

        categoriesModel = new CategoriesModel();
        categoriesModel.setTypeCategory(typeCategory);
        categoriesModel.setCreatedAt(Instant.now());
        categoriesModel.setUser(userModel);
        return categoriesRepository.save(categoriesModel);
    }

    public CategoriesModel updateCategories(
            CategoriesModel categoriesModel,
            String typeCategories,
            UserModel userModel
    ) {

        CategoriesModel category = categoriesRepository.findByUserAndId(
                userModel,
                categoriesModel.getId()
        );


        if (category == null) {
            throw new CategoryDoesNotBelongToUserException("This category does not belong to the user");
        }

        if (typeCategories == null || typeCategories.isBlank()) {
            throw new CategoryTypeEmptyException("The category type is required");
        }


        category.setTypeCategory(typeCategories);


        return  categoriesRepository.save(category);
    }

    public List<CategoriesModel> getCategoriesByUserAndNull(UserModel userModel) {
        return categoriesRepository.findByUserOrUserIsNullList(userModel);
    }

    public void deleteCategories(UserModel userModel, long categoriesModelId) {

        CategoriesModel categoriesModel = categoriesRepository.findByUserAndId(userModel, categoriesModelId);
        if (categoriesModel == null) {
            throw new CategoryNotFoundException("Category not found");
        }
        categoriesRepository.delete(categoriesModel);
    }
}
