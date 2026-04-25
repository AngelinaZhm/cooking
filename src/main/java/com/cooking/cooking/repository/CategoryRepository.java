package com.cooking.cooking.repository;

import com.cooking.cooking.model.Category;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CategoryRepository extends MongoRepository<Category, String> {
}
