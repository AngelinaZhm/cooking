package com.cooking.cooking.repository;

import com.cooking.cooking.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CommentRepository extends MongoRepository<User, String> {
}
