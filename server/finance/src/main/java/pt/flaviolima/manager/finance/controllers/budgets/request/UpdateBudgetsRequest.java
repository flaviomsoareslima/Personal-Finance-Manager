package pt.flaviolima.manager.finance.controllers.budgets.request;


import com.fasterxml.jackson.annotation.JsonProperty;
import org.aspectj.bridge.IMessage;
import org.springframework.security.core.Authentication;

import pt.flaviolima.manager.finance.model.BudgetsModel;

import java.time.Instant;

public class UpdateBudgetsRequest {

    @JsonProperty("id")
    private long id;
    @JsonProperty("title")
    private String title;
    @JsonProperty("max_value")
    private long maxValue;
    @JsonProperty("start_date")
    private Instant startDate;
    @JsonProperty("end_date")
    private Instant endDate;
    @JsonProperty("is_recurrent")
    private boolean isRecurrent;

    public UpdateBudgetsRequest() {
    }

    public UpdateBudgetsRequest(long id, String title, long maxValue, Instant startDate, Instant endDate, boolean isRecurrent) {
        this.id = id;
        this.title = title;
        this.maxValue = maxValue;
        this.startDate = startDate;
        this.endDate = endDate;
        this.isRecurrent = isRecurrent;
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
}
