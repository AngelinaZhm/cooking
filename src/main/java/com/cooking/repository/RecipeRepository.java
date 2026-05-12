package com.cooking.repository;

import com.cooking.model.Recipe;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;


public interface RecipeRepository extends MongoRepository<Recipe, String> {
    List<Recipe> findByTitleContainingIgnoreCase(String query);
}
