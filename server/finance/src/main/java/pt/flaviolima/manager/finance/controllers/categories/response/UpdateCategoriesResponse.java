package pt.flaviolima.manager.finance.controllers.categories.response;

public class UpdateCategoriesResponse {

    private final CategoriesDTO category;

    public UpdateCategoriesResponse(CategoriesDTO category) {
        this.category = category;
    }

    public CategoriesDTO getCategory() {
        return category;
    }
}
