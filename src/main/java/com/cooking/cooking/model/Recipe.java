package com.cooking.cooking.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

import java.util.HashSet;
import java.util.Set;

@Document(collection = "recipes") // Замість @Entity та @Table
public class Recipe {

    @Id // Тепер це String, MongoDB сама генерує складні ID (наприклад, "65f1a...")
    private String id;

    private String title;
    private String description;
    private String steps;
    private Integer calories;
    private Integer prepTimeMinutes;
    private String difficulty;
    private Integer servings;
    private String imageUrl;

    // Додай це в Recipe.java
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

    // @DocumentReference — це аналог @ManyToOne.
    // У БД буде зберігатися тільки ID категорії або автора.
    @DocumentReference
    private Category category;

    @DocumentReference
    private User author;

    // Для списків у Mongo також використовуємо @DocumentReference
    @DocumentReference
    private Set<Ingredient> ingredients = new HashSet<>();

    public Recipe() {
    }

    // Оновлений конструктор (з String id замість Long)
    public Recipe(String title, String description, String steps, Integer calories, Category category, User author) {
        this.title = title;
        this.description = description;
        this.steps = steps;
        this.calories = calories;
        this.category = category;
        this.author = author;
    }

    // Геттери та Сеттери (зміни тип id на String)
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    // Решта геттерів та сеттерів залишаються такими самими...
    // (Просто переконайся, що типи Category, User та Ingredient теж змінені на @Document)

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