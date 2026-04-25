package com.cooking.cooking.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

@Document(collection = "comments")
public class Comment {

    @Id
    private String id; // Для MongoDB просто String id без @GeneratedValue

    private String text; // @Column більше не потрібен

    // Використовуємо @DocumentReference для зв'язку між документами
    @DocumentReference
    private Recipe recipe;

    @DocumentReference
    private User user;

    public Comment() {
    }

    // Геттери та сеттери (змінено тип id на String)
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Recipe getRecipe() {
        return recipe;
    }

    public void setRecipe(Recipe recipe) {
        this.recipe = recipe;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}