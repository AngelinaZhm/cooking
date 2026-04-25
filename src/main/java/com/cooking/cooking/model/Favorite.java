package com.cooking.cooking.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

@Document(collection = "favorites")
public class Favorite {

    @Id
    private String id; // Для Mongo просто String без додаткових анотацій

    @DocumentReference
    private User user;

    @DocumentReference
    private Recipe recipe;

    public Favorite() {
    }

    // Геттери та сеттери з виправленими типами
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Recipe getRecipe() {
        return recipe;
    }

    public void setRecipe(Recipe recipe) {
        this.recipe = recipe;
    }
}