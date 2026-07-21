package pt.flaviolima.manager.finance.controllers.categories.response;

import java.util.List;

public class GetCategoriesResponse {

    private final List<CategoriesDTO> categories;

    public GetCategoriesResponse(List<CategoriesDTO> categories) {
        this.categories = categories;
    }

    public List<CategoriesDTO> getCategories() {
        return categories;
    }
}
