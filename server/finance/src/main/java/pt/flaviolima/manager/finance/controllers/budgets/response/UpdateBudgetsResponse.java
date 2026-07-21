package pt.flaviolima.manager.finance.controllers.budgets.response;

public class UpdateBudgetsResponse {

    private final BudgetsDTO budgets;

    public UpdateBudgetsResponse(BudgetsDTO budgets) {
        this.budgets = budgets;
    }

    public BudgetsDTO getBudgets() {
        return budgets;
    }
}
