package pt.flaviolima.manager.finance.controllers.categories.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

public class CreateCategoryResponse {

    private final CategoriesDTO category;

    public CreateCategoryResponse(CategoriesDTO category) {
        this.category = category;
    }

    public CategoriesDTO getCategory() {
        return category;
    }
}
