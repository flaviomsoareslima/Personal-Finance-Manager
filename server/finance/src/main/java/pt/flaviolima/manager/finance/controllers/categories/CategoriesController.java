package pt.flaviolima.manager.finance.controllers.categories;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import pt.flaviolima.manager.finance.controllers.categories.request.CreateCategoryRequest;
import pt.flaviolima.manager.finance.controllers.categories.response.CategoriesDTO;

import pt.flaviolima.manager.finance.controllers.categories.response.CreateCategoryResponse;

import pt.flaviolima.manager.finance.controllers.categories.response.GetCategoriesResponse;

import pt.flaviolima.manager.finance.controllers.categories.response.UpdateCategoriesResponse;
import pt.flaviolima.manager.finance.model.CategoriesModel;
import pt.flaviolima.manager.finance.model.UserModel;
import pt.flaviolima.manager.finance.service.categories.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/categories")
public class CategoriesController {

    private final CategoriesService categoriesService;

    public CategoriesController(CategoriesService categoriesService) {
        this.categoriesService = categoriesService;
    }


    //create
    @PostMapping("/")
    public ResponseEntity<CreateCategoryResponse> createCategory(@Valid @RequestBody CreateCategoryRequest createCategoryRequest, Authentication authentication) {
        UserModel userModel = (UserModel) authentication.getPrincipal();


        CategoriesModel categoriesModel;
        try {
            categoriesModel = categoriesService.createCategory(createCategoryRequest.getTypeCategory(), userModel);
        } catch (CategoryAlreadyExistsException exception) {
            return ResponseEntity.status(HttpStatusCode.valueOf(409)).build();
        }

        if (categoriesModel == null) {
            return ResponseEntity.status(HttpStatusCode.valueOf(409)).build();
        }
        CategoriesDTO category = new CategoriesDTO(
                categoriesModel.getId(),
                categoriesModel.getTypeCategory(),
                categoriesModel.getCreatedAt(),
                categoriesModel.getUpdatedAt()
        );
        CreateCategoryResponse createCategoryResponse = new CreateCategoryResponse(category);
        return ResponseEntity.ok(createCategoryResponse);


    }
    //update
    @PutMapping("/")
    public ResponseEntity<UpdateCategoriesResponse> updateCategory(@Valid @RequestBody CategoriesModel categoriesModel, String typeCategory, Authentication authentication) {
        UserModel userModel = (UserModel) authentication.getPrincipal();
        try {
            categoriesModel = categoriesService.updateCategories(categoriesModel, typeCategory, userModel);
        } catch (CategoryDoesNotBelongToUserException exception) {
            return ResponseEntity.status(HttpStatusCode.valueOf(403)).build();
        } catch (CategoryTypeEmptyException exception) {
            return ResponseEntity.status(HttpStatusCode.valueOf(400)).build();
        }

        CategoriesDTO category = new CategoriesDTO(
                categoriesModel.getId(),
                categoriesModel.getTypeCategory(),
                categoriesModel.getCreatedAt(),
                categoriesModel.getUpdatedAt()
        );

        UpdateCategoriesResponse updateCategoriesResponse = new UpdateCategoriesResponse(category);
        return ResponseEntity.ok(updateCategoriesResponse);
    }

    //get
    @GetMapping("/")
    public ResponseEntity<GetCategoriesResponse> getCategories(Authentication authentication) {

        UserModel userModel = (UserModel) authentication.getPrincipal();
        List<CategoriesModel> categoriesModel = categoriesService.getCategoriesByUserAndNull(userModel);
        List<CategoriesDTO> categories = new ArrayList<>();

        for(CategoriesModel model : categoriesModel) {
            CategoriesDTO category = new CategoriesDTO(
                    model.getId(),
                    model.getTypeCategory(),
                    model.getCreatedAt(),
                    model.getUpdatedAt()
            );
            categories.add(category);

        }
        GetCategoriesResponse getCategoryResponse = new GetCategoriesResponse(categories);
        return ResponseEntity.ok(getCategoryResponse);
    }



    //delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(
            Authentication authentication,
            @PathVariable("id") long categoriesModelId
    ) {
        UserModel userModel = (UserModel) authentication.getPrincipal();

        try {
            categoriesService.deleteCategories(userModel, categoriesModelId);
        } catch(CategoryNotFoundException exception){
            return ResponseEntity.status(HttpStatusCode.valueOf(403)).build();
        }

        return ResponseEntity.noContent().build();
    }
}
