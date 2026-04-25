package com.cooking.cooking.controller;

import com.cooking.cooking.model.Category;
import com.cooking.cooking.model.Recipe;
import com.cooking.cooking.model.User;
import com.cooking.cooking.repository.CategoryRepository;
import com.cooking.cooking.repository.UserRepository;
import com.cooking.cooking.service.RecipeService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
public class RecipeFormController {
    private final RecipeService recipeService;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public RecipeFormController(RecipeService recipeService, CategoryRepository categoryRepository, UserRepository userRepository) {
        this.recipeService = recipeService;
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    @PostMapping("/recipes/new")
    public String createRecipe(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String steps,
            @RequestParam Integer calories,
            @RequestParam Integer prepTimeMinutes,
            @RequestParam String difficulty,
            @RequestParam Integer servings,
            @RequestParam String imageUrl,
            @RequestParam String categoryId // ВИПРАВЛЕНО: Змінено Long на String
    ) {
        // Тепер findById(String) буде працювати коректно з MongoRepository
        Optional<Category> category = categoryRepository.findById(categoryId);
        Optional<User> author = userRepository.findAll().stream().findFirst();

        if (category.isEmpty() || author.isEmpty()) {
            return "redirect:/recipes/new";
        }

        Recipe recipe = new Recipe(
                title,
                description,
                steps,
                calories,
                prepTimeMinutes,
                difficulty,
                servings,
                imageUrl,
                category.get(),
                author.get()
        );
        recipeService.save(recipe);
        return "redirect:/recipes";
    }
}