package pt.flaviolima.manager.finance.controllers.categories.response;

import pt.flaviolima.manager.finance.model.UserModel;

import java.time.Instant;

public class CategoriesDTO {

    private long id;
    private String typeCategory;
    private Instant createdAt;
    private Instant updatedAt;


    public CategoriesDTO() {
    }

    public CategoriesDTO(long id, String typeCategory, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.typeCategory = typeCategory;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;

    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTypeCategory() {
        return typeCategory;
    }

    public void setTypeCategory(String typeCategory) {
        this.typeCategory = typeCategory;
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


}
