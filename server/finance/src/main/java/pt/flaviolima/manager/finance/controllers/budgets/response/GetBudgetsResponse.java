package pt.flaviolima.manager.finance.controllers.budgets.response;

import java.util.List;

public class GetBudgetsResponse {

    private final List<BudgetsDTO> budgets;

    public GetBudgetsResponse(List<BudgetsDTO> budgets) {
        this.budgets = budgets;
    }

    public List<BudgetsDTO> getBudgets() {
        return budgets;
    }
}
