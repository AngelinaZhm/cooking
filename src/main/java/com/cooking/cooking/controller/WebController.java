package com.cooking.cooking.controller;

import com.cooking.cooking.model.Recipe;
import com.cooking.cooking.repository.CategoryRepository;
import com.cooking.cooking.repository.RecipeRepository;
import com.cooking.cooking.service.RecipeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
@RequestMapping
public class WebController {
    private final RecipeService recipeService;
    private final RecipeRepository recipeRepository;
    private final CategoryRepository categoryRepository;

    public WebController(RecipeService recipeService, RecipeRepository recipeRepository, CategoryRepository categoryRepository) {
        this.recipeService = recipeService;
        this.recipeRepository = recipeRepository;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("recipes", recipeService.getAllRecipes().stream().limit(6).toList());
        model.addAttribute("categories", categoryRepository.findAll());
        return "index";
    }

    @GetMapping("/contacts")
    public String contacts() {
        return "contacts";
    }

    @GetMapping("/recipes")
    public String recipes(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("recipes", recipeService.searchRecipes(q));
        model.addAttribute("categories", categoryRepository.findAll());
        return "recipes";
    }

    @GetMapping("/recipes/{id}")
    public String recipeDetails(@PathVariable String id, Model model) { // ВИПРАВЛЕНО: Long -> String
        Optional<Recipe> recipe = recipeRepository.findById(id); // Тепер знайде за String ID
        if (recipe.isEmpty()) {
            return "redirect:/recipes";
        }
        model.addAttribute("recipe", recipe.get());
        return "recipe-details";
    }

    @GetMapping("/recipes/new")
    public String newRecipe(Model model) {
        model.addAttribute("categories", categoryRepository.findAll());
        return "recipe-new";
    }

    @GetMapping("/meal-planner")
    public String mealPlanner(Model model) {
        model.addAttribute("recipes", recipeService.getAllRecipes());
        return "meal-planner";
    }
}