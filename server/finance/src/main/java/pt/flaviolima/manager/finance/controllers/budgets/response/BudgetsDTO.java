package pt.flaviolima.manager.finance.controllers.budgets.response;

import pt.flaviolima.manager.finance.model.CategoriesModel;

import java.time.Instant;

public class BudgetsDTO {

    private long id;
    private String title;
    private Instant createdAt;
    private Instant updatedAt;
    private long maxValue;
    private Instant startDate;
    private Instant endDate;
    private boolean isRecurrent;
    private CategoriesModel category;

    public BudgetsDTO() {
    }

    public BudgetsDTO(long id, String title, Instant createdAt, Instant updatedAt, long maxValue, Instant startDate, Instant endDate, boolean isRecurrent, CategoriesModel category) {
        this.id = id;
        this.title = title;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.maxValue = maxValue;
        this.startDate = startDate;
        this.endDate = endDate;
        this.isRecurrent = isRecurrent;
        this.category = category;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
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

    public CategoriesModel getCategory() {
        return category;
    }

    public void setCategory(CategoriesModel category) {
        this.category = category;
    }
}
