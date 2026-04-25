package com.cooking.cooking.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

@Document(collection = "ingredients")
public class Ingredient {

    @Id
    private String id;

    @Indexed(unique = true) // Замість Column(unique = true) для MongoDB
    private String name;

    public Ingredient() {
    }

    public Ingredient(String name) {
        this.name = name;
    }

    // ВИПРАВЛЕНО: тип повернення String
    public String getId() {
        return id;
    }

    // ВИПРАВЛЕНО: параметр типу String
    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}