package com.cooking.cooking.repository;

import com.cooking.cooking.model.Favorite;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FavoriteRepository extends MongoRepository<Favorite, String> {
}
