package pt.flaviolima.manager.finance.controllers.budgets.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jdk.jfr.BooleanFlag;
import pt.flaviolima.manager.finance.model.CategoriesModel;
import pt.flaviolima.manager.finance.model.UserModel;

import java.time.Instant;

public class CreateBudgetsRequest {

    @NotBlank(message = "Title is required")
    @JsonProperty("title")
    private String title;
    @JsonProperty("user")
    @NotBlank
    private UserModel userModel;
    @JsonProperty("max_value")
    @NotBlank
    @Positive
    private long maxValue;
    @JsonProperty("start_date")
    @NotBlank
    private Instant startDate;
    @JsonProperty("end_date")
    private Instant endDate;
    @JsonProperty("is_recurrent")
    @NotBlank
    @BooleanFlag
    private boolean isRecurrent;
    @JsonProperty("category")
    @NotBlank
    private CategoriesModel categoriesModel;

    public CreateBudgetsRequest() {
    }

    public CreateBudgetsRequest(String title, UserModel userModel, long maxValue, Instant startDate, Instant endDate, boolean isRecurrent, CategoriesModel categoriesModel) {
        this.title = title;
        this.userModel = userModel;
        this.maxValue = maxValue;
        this.startDate = startDate;
        this.endDate = endDate;
        this.isRecurrent = isRecurrent;
        this.categoriesModel = categoriesModel;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public UserModel getUserModel() {
        return userModel;
    }

    public void setUserModel(UserModel userModel) {
        this.userModel = userModel;
    }

    public long getMaxValue() {
        return maxValue;
    }

    public void setMaxValue(long maxValue) {
        this.maxValue = maxValue;
    }

    public Instant getStartDate() {
        return startDate;
    }

    public void setStartDate(Instant startDate) {
        this.startDate = startDate;
    }

    public Instant getEndDate() {
        return endDate;
    }

    public void setEndDate(Instant endDate) {
        this.endDate = endDate;
    }

    public boolean isRecurrent() {
        return isRecurrent;
    }

    public void setRecurrent(boolean recurrent) {
        isRecurrent = recurrent;
    }

    public CategoriesModel getCategoriesModel() {
        return categoriesModel;
    }

    public void setCategoriesModel(CategoriesModel categoriesModel) {
        this.categoriesModel = categoriesModel;
    }
}
