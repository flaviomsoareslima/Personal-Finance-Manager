package pt.flaviolima.manager.finance.controllers.categories.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

public class CreateCategoryRequest {

    @NotBlank(message = "The type of category is required")
    @JsonProperty("typeCategory")
    private String typeCategory;

    public CreateCategoryRequest() {
    }

    public CreateCategoryRequest(String typeCategory) {
        this.typeCategory = typeCategory;
    }

    public String getTypeCategory() {
        return typeCategory;
    }

    public void setTypeCategory(String typeCategory) {
        this.typeCategory = typeCategory;
    }
}
