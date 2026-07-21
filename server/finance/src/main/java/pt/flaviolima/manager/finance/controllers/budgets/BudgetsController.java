package pt.flaviolima.manager.finance.controllers.budgets;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import pt.flaviolima.manager.finance.controllers.budgets.request.CreateBudgetsRequest;
import pt.flaviolima.manager.finance.controllers.budgets.request.UpdateBudgetsRequest;
import pt.flaviolima.manager.finance.controllers.budgets.response.BudgetsDTO;
import pt.flaviolima.manager.finance.controllers.budgets.response.CreateBudgetsResponse;
import pt.flaviolima.manager.finance.controllers.budgets.response.GetBudgetsResponse;
import pt.flaviolima.manager.finance.controllers.budgets.response.UpdateBudgetsResponse;
import pt.flaviolima.manager.finance.model.BudgetsModel;
import pt.flaviolima.manager.finance.model.UserModel;
import pt.flaviolima.manager.finance.service.budget.BudgetDoesNotExistException;
import pt.flaviolima.manager.finance.service.budget.BudgetNotFoundException;
import pt.flaviolima.manager.finance.service.budget.BudgetTitleAlreadyInUseException;
import pt.flaviolima.manager.finance.service.budget.BudgetsService;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/budget")
public class BudgetsController {

    private final BudgetsService budgetsService;

    public BudgetsController(BudgetsService budgetsService) {
        this.budgetsService = budgetsService;
    }

    //Create
    @PostMapping("/")
    public ResponseEntity<CreateBudgetsResponse> createBudget(@Valid @RequestBody CreateBudgetsRequest createBudgetsRequest, Authentication authentication) {
        UserModel userModel = (UserModel) authentication.getPrincipal();

        BudgetsModel budgetsModel;
        try {
            budgetsModel = budgetsService.createBudget(
                    createBudgetsRequest.getTitle(),
                    userModel,
                    createBudgetsRequest.getMaxValue(),
                    createBudgetsRequest.getStartDate(),
                    createBudgetsRequest.getEndDate(),
                    createBudgetsRequest.isRecurrent(),
                    createBudgetsRequest.getCategoriesModel()
            );
        } catch (BudgetTitleAlreadyInUseException exception) {
            return ResponseEntity.status(HttpStatusCode.valueOf(409)).build();
        }

        BudgetsDTO budgets = new BudgetsDTO(
                budgetsModel.getId(),
                budgetsModel.getTitle(),
                budgetsModel.getCreatedAt(),
                budgetsModel.getUpdatedAt(),
                budgetsModel.getMaxValueCents(),
                budgetsModel.getStartDate(),
                budgetsModel.getEndDate(),
                budgetsModel.isRecurrent(),
                budgetsModel.getCategory()
        );
        CreateBudgetsResponse createBudgetsResponse = new CreateBudgetsResponse(budgets);

        return ResponseEntity.ok(createBudgetsResponse);
    }
    //update
    @PutMapping("/")
    public ResponseEntity<UpdateBudgetsResponse> updateBudget(
            @Valid @RequestBody UpdateBudgetsRequest updateBudgetsRequest,
            Authentication authentication
        ) {
            UserModel userModel = (UserModel) authentication.getPrincipal();
            try {
                BudgetsModel budgetsModel = budgetsService.updateBudget(
                        updateBudgetsRequest.getId(),
                        userModel,
                        updateBudgetsRequest.getTitle(),
                        updateBudgetsRequest.getMaxValue(),
                        updateBudgetsRequest.getStartDate(),
                        updateBudgetsRequest.getEndDate(),
                        updateBudgetsRequest.isRecurrent()
                );

                BudgetsDTO budget = new BudgetsDTO(
                        budgetsModel.getId(),
                        budgetsModel.getTitle(),
                        budgetsModel.getCreatedAt(),
                        budgetsModel.getUpdatedAt(),
                        budgetsModel.getMaxValueCents(),
                        budgetsModel.getStartDate(),
                        budgetsModel.getEndDate(),
                        budgetsModel.isRecurrent(),
                        budgetsModel.getCategory()

                );

                UpdateBudgetsResponse updateBudgetsResponse = new UpdateBudgetsResponse(budget);
                return ResponseEntity.ok(updateBudgetsResponse);

            } catch (BudgetDoesNotExistException exception) {
                return ResponseEntity.status(HttpStatusCode.valueOf(409)).build();
            }



        }
    //get
    @GetMapping("/")
    public ResponseEntity<GetBudgetsResponse> getBudgets(Authentication authentication) {

        UserModel userModel = (UserModel) authentication.getPrincipal();
        List<BudgetsModel> budgetsModel = budgetsService.getBudgetsByUser(userModel);
        List<BudgetsDTO> budgets = new ArrayList<>();

        for(BudgetsModel model : budgetsModel) {
            BudgetsDTO budget = new BudgetsDTO(
                    model.getId(),
                    model.getTitle(),
                    model.getCreatedAt(),
                    model.getUpdatedAt(),
                    model.getMaxValueCents(),
                    model.getStartDate(),
                    model.getEndDate(),
                    model.isRecurrent(),
                    model.getCategory()
            );
            budgets.add(budget);

        }
        GetBudgetsResponse getBudgetsResponse = new GetBudgetsResponse(budgets);
        return ResponseEntity.ok(getBudgetsResponse);
    }
    //delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBudget(Authentication authentication, @PathVariable("id") long budgetsModelId) {
        UserModel userModel = (UserModel) authentication.getPrincipal();
        try {
            budgetsService.deleteBudget(userModel, budgetsModelId);
        } catch(BudgetNotFoundException exception){
            return ResponseEntity.status(HttpStatusCode.valueOf(200)).build();
        }

        return ResponseEntity.noContent().build();
    }

}
