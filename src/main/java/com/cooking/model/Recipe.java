package com.cooking.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

import java.util.HashSet;
import java.util.Set;

@Document(collection = "recipes")
public class Recipe {

    @Id
    private String id;

    private String title;
    private String description;
    private String steps;
    private Integer calories;
    private Integer prepTimeMinutes;
    private String difficulty;
    private Integer servings;
    private String imageUrl;

    public Recipe(String title, String description, String steps, Integer calories,
                  Integer prepTimeMinutes, String difficulty, Integer servings,
                  String imageUrl, Category category, User author) {
        this.title = title;
        this.description = description;
        this.steps = steps;
        this.calories = calories;
        this.prepTimeMinutes = prepTimeMinutes;
        this.difficulty = difficulty;
        this.servings = servings;
        this.imageUrl = imageUrl;
        this.category = category;
        this.author = author;
    }

    @DocumentReference
    private Category category;

    @DocumentReference
    private User author;

    @DocumentReference
    private Set<Ingredient> ingredients = new HashSet<>();

    public Recipe() {
    }

    public Recipe(String title, String description, String steps, Integer calories, Category category, User author) {
        this.title = title;
        this.description = description;
        this.steps = steps;
        this.calories = calories;
        this.category = category;
        this.author = author;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }


    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getSteps() { return steps; }
    public void setSteps(String steps) { this.steps = steps; }
    public Integer getCalories() { return calories; }
    public void setCalories(Integer calories) { this.calories = calories; }
    public Integer getPrepTimeMinutes() { return prepTimeMinutes; }
    public void setPrepTimeMinutes(Integer prepTimeMinutes) { this.prepTimeMinutes = prepTimeMinutes; }
    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
    public Integer getServings() { return servings; }
    public void setServings(Integer servings) { this.servings = servings; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public User getAuthor() { return author; }
    public void setAuthor(User author) { this.author = author; }
    public Set<Ingredient> getIngredients() { return ingredients; }
    public void setIngredients(Set<Ingredient> ingredients) { this.ingredients = ingredients; }
}