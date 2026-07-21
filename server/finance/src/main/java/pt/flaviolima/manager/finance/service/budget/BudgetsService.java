package pt.flaviolima.manager.finance.service.budget;

import org.springframework.stereotype.Service;
import pt.flaviolima.manager.finance.model.BudgetsModel;
import pt.flaviolima.manager.finance.model.CategoriesModel;
import pt.flaviolima.manager.finance.model.UserModel;
import pt.flaviolima.manager.finance.repository.BudgetsRepository;

import java.time.Instant;
import java.util.List;

@Service
public class BudgetsService {

    private final BudgetsRepository budgetsRepository;

    public BudgetsService(BudgetsRepository budgetsRepository) {
        this.budgetsRepository = budgetsRepository;
    }

    public BudgetsModel createBudget (
            String title,
            UserModel userModel,
            long maxValue,
            Instant startDate,
            Instant endDate,
            boolean isRecurrent,
            CategoriesModel categoriesModel
    ) {

        BudgetsModel budgetsModel = budgetsRepository.findByTitleAndUser(title, userModel);

        if(budgetsModel != null) {
            throw new BudgetTitleAlreadyInUseException("This budget already exists");
        }


        budgetsModel = new BudgetsModel();
        budgetsModel.setTitle(title);
        budgetsModel.setCreatedAt(Instant.now());
        budgetsModel.setUser(userModel);
        budgetsModel.setMaxValueCents(maxValue);
        budgetsModel.setStartDate(startDate);
        budgetsModel.setEndDate(endDate);
        budgetsModel.setRecurrent(isRecurrent);
        budgetsModel.setCategory(categoriesModel);
        return budgetsRepository.save(budgetsModel);
    }

    public BudgetsModel updateBudget(
            long id,
            UserModel userModel,
            String title,
            long maxValue,
            Instant startDate,
            Instant endDate,
            boolean isRecurrent
    ) {



        BudgetsModel budgetsModel = budgetsRepository.findByUserAndId(userModel, id);

        if (budgetsModel == null) {
            throw new BudgetDoesNotExistException("Budget does not exist");
        }

        budgetsModel.setTitle(title);
        budgetsModel.setMaxValueCents(maxValue);
        budgetsModel.setStartDate(startDate);
        budgetsModel.setEndDate(endDate);
        budgetsModel.setRecurrent(isRecurrent);
        return budgetsRepository.save(budgetsModel);

    }

    public List<BudgetsModel> getBudgetsByUser(UserModel userModel) {
        return budgetsRepository.findByUser(userModel);
    }

    public void deleteBudget(UserModel userModel, long budgetsModelId) {

        BudgetsModel budgetsModel = budgetsRepository.findByUserAndId(userModel, budgetsModelId);
        if (budgetsModel == null) {
            throw new BudgetNotFoundException("Budget not found");
        }
        budgetsRepository.delete(budgetsModel);
    }
}
