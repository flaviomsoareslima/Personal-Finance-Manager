package pt.flaviolima.manager.finance.controllers.budgets.response;

import pt.flaviolima.manager.finance.model.CategoriesModel;
import pt.flaviolima.manager.finance.model.UserModel;

import java.time.Instant;

public class CreateBudgetsResponse {

    private final BudgetsDTO budgets;

    public CreateBudgetsResponse(BudgetsDTO budgets) {
        this.budgets = budgets;
    }

    public BudgetsDTO getBudgets() {
        return budgets;
    }
}
