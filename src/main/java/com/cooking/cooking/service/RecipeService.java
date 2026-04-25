package com.cooking.cooking.service;

import com.cooking.cooking.model.Recipe;
import com.cooking.cooking.repository.RecipeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecipeService {
    private final RecipeRepository recipeRepository;

    public RecipeService(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }

    // Додамо метод пошуку за ID, бо він точно знадобиться в контролерах
    public Optional<Recipe> getRecipeById(String id) { // Тип String!
        return recipeRepository.findById(id);
    }

    public List<Recipe> searchRecipes(String query) {
        if (query == null || query.isBlank()) {
            return recipeRepository.findAll();
        }
        return recipeRepository.findByTitleContainingIgnoreCase(query);
    }

    public Recipe save(Recipe recipe) {
        return recipeRepository.save(recipe);
    }

    public void deleteById(String id) { // Тип String!
        recipeRepository.deleteById(id);
    }
}