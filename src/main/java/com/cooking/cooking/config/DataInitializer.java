package com.cooking.cooking.config;

import com.cooking.cooking.model.Category;
import com.cooking.cooking.model.Ingredient;
import com.cooking.cooking.model.Recipe;
import com.cooking.cooking.model.User;
import com.cooking.cooking.repository.CategoryRepository;
import com.cooking.cooking.repository.IngredientRepository;
import com.cooking.cooking.repository.RecipeRepository;
import com.cooking.cooking.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(
            UserRepository userRepository,
            CategoryRepository categoryRepository,
            IngredientRepository ingredientRepository,
            RecipeRepository recipeRepository
    ) {
        return args -> {
            // Очищення або перевірка наявності даних
            if (recipeRepository.count() > 0) {
                return;
            }

            // 1. Користувач (Автор)
            User author = new User();
            author.setFullName("Admin Kitchen");
            author.setEmail("admin@cooking.local");
            author.setPasswordHash("demo");
            author = userRepository.save(author);

            // 2. Категорії
            Category soups = categoryRepository.save(new Category("Супи", "Гарячі домашні супи"));
            Category mains = categoryRepository.save(new Category("Основні страви", "Ситні страви на обід та вечерю"));
            Category salads = categoryRepository.save(new Category("Салати", "Легкі та поживні салати"));
            Category breakfasts = categoryRepository.save(new Category("Сніданки", "Швидкі домашні сніданки"));
            Category baking = categoryRepository.save(new Category("Випічка", "Домашня випічка"));
            Category desserts = categoryRepository.save(new Category("Десерти", "Солодкі страви"));

            // 3. Інгредієнти
            Map<String, Ingredient> ingredientsMap = new HashMap<>();
            Ingredient chicken = ing(ingredientRepository, ingredientsMap, "Курка");
            Ingredient potato = ing(ingredientRepository, ingredientsMap, "Картопля");
            Ingredient carrot = ing(ingredientRepository, ingredientsMap, "Морква");
            Ingredient onion = ing(ingredientRepository, ingredientsMap, "Цибуля");
            Ingredient beet = ing(ingredientRepository, ingredientsMap, "Буряк");
            Ingredient cabbage = ing(ingredientRepository, ingredientsMap, "Капуста");
            Ingredient tomato = ing(ingredientRepository, ingredientsMap, "Помідор");
            Ingredient cucumber = ing(ingredientRepository, ingredientsMap, "Огірок");
            Ingredient egg = ing(ingredientRepository, ingredientsMap, "Яйце");
            Ingredient flour = ing(ingredientRepository, ingredientsMap, "Борошно");
            Ingredient sugar = ing(ingredientRepository, ingredientsMap, "Цукор");
            Ingredient cottageCheese = ing(ingredientRepository, ingredientsMap, "Сир кисломолочний");
            Ingredient pasta = ing(ingredientRepository, ingredientsMap, "Паста");
            Ingredient mincedMeat = ing(ingredientRepository, ingredientsMap, "Фарш");
            Ingredient mushroom = ing(ingredientRepository, ingredientsMap, "Печериці");
            Ingredient buckwheat = ing(ingredientRepository, ingredientsMap, "Гречка");
            Ingredient sourCream = ing(ingredientRepository, ingredientsMap, "Сметана");
            Ingredient milk = ing(ingredientRepository, ingredientsMap, "Молоко");
            Ingredient butter = ing(ingredientRepository, ingredientsMap, "Вершкове масло");

            // 4. Рецепти (ПОВНИЙ СПИСОК)

            // СУПИ
            recipeRepository.save(recipe("Курячий суп", "Легкий суп на курячому бульйоні.", "1. Відварити курку. 2. Додати картоплю та моркву. 3. Подавати з зеленню.", 290, 45, "Легко", 4, "https://images.unsplash.com/photo-1547592166-23ac45744acd", soups, author, Set.of(chicken, potato, carrot, onion)));
            recipeRepository.save(recipe("Борщ український", "Класичний борщ із буряком та томатом.", "1. Зварити бульйон. 2. Протушкувати буряк. 3. З'єднати овочі.", 340, 70, "Середньо", 6, "https://images.unian.net/photos/2020_04/thumb_files/1200_0_1588081977-7108.jpg", soups, author, Set.of(beet, cabbage, potato, carrot, onion, tomato, sourCream)));
            recipeRepository.save(recipe("Сирний крем-суп", "Ніжний суп з овочами та вершковим сиром.", "1. Відварити овочі. 2. Подрібнити блендером. 3. Додати сир.", 320, 35, "Легко", 3, "https://klopotenko.com/wp-content/uploads/2020/07/syrnyy-sup_sitewebukr_new-1000x600.jpg", soups, author, Set.of(potato, onion, carrot, milk)));

            // ОСНОВНІ СТРАВИ
            recipeRepository.save(recipe("Котлети домашні", "Соковиті котлети з домашнього фаршу.", "1. Змішати фарш з цибулею. 2. Сформувати котлети. 3. Обсмажити.", 410, 40, "Середньо", 4, "https://klopotenko.com/wp-content/uploads/2025/11/1j5a1352-img.jpg", mains, author, Set.of(mincedMeat, onion, egg)));
            recipeRepository.save(recipe("Паста з грибами", "Паста у вершковому соусі з печерицями.", "1. Відварити пасту. 2. Обсмажити гриби. 3. Додати соус.", 480, 30, "Легко", 2, "https://nssz.com.ua/image/catalog/blog/2020/pasta.jpg", mains, author, Set.of(pasta, mushroom, onion, sourCream)));
            recipeRepository.save(recipe("Гречка з м'ясом", "Ситна вечеря з розсипчастої гречки.", "1. Відварити гречку. 2. Окремо обсмажити м'ясо. 3. Змішати.", 380, 40, "Легко", 4, "https://images.unian.net/photos/2023_04/thumb_files/1000_545_1681214513-2950.jpg", mains, author, Set.of(buckwheat, chicken, onion)));

            // САЛАТИ
            recipeRepository.save(recipe("Грецький салат", "Свіжий салат з овочами та сиром фета.", "1. Нарізати овочі кубиками. 2. Додати оливки. 3. Заправити олією.", 220, 15, "Легко", 2, "https://images.unian.net/photos/2019_12/thumb_files/1200_0_1577273929-5877.jpg", salads, author, Set.of(tomato, cucumber, onion)));
            recipeRepository.save(recipe("Цезар з куркою", "Класичний салат Цезар з курячим філе.", "1. Обсмажити курку. 2. Змішати салат, сухарі та сир. 3. Заправити соусом.", 350, 25, "Середньо", 3, "https://klopotenko.com/wp-content/uploads/2022/01/cezar-z-kyrkou-i-tomatamu_sitewebukr.jpg?v=1720546600", salads, author, Set.of(chicken, flour)));

            // СНІДАНКИ
            recipeRepository.save(recipe("Сирники", "Ніжні сирники з кисломолочного сиру.", "1. Змішати сир, яйце, цукор. 2. Обсмажити до скоринки.", 330, 25, "Легко", 3, "https://images.unian.net/photos/2021_02/thumb_files/1200_0_1613373803-2196.jpg", breakfasts, author, Set.of(cottageCheese, egg, sugar, flour)));
            recipeRepository.save(recipe("Омлет класичний", "Пишний омлет на сніданок.", "1. Збити яйця з молоком. 2. Вилити на пательню. 3. Готувати під кришкою.", 210, 10, "Легко", 1, "https://klopotenko.com/wp-content/uploads/2023/09/omlet-klopotenko-img.jpg?v=1720542951", breakfasts, author, Set.of(egg, milk, butter)));

            // ВИПІЧКА ТА ДЕСЕРТИ
            recipeRepository.save(recipe("Шоколадний кекс", "Вологий кекс із насиченим смаком какао.", "1. Змішати сухі інгредієнти. 2. Додати рідкі. 3. Випікати 40 хв.", 450, 50, "Середньо", 6, "https://shuba.life/static/content/thumbs/1824x912/0/5a/q7soxb---c2x1x29px66p-rc-up--883c900f0b7c02c63d5c44e5320095a0.jpg", desserts, author, Set.of(flour, sugar, egg, milk)));
            recipeRepository.save(recipe("Яблучний пиріг", "Ароматна шарлотка з яблуками.", "1. Збити яйця з цукром. 2. Додати борошно. 3. Залити яблука і пекти.", 310, 55, "Середньо", 8, "https://img.tsn.ua/cached/351/tsn-fc8d4bb0191801bebf97b41f256288af/thumbs/1200x630/a9/00/6db973de0478d8cbea1b27c0a46700a9.jpeg", baking, author, Set.of(flour, egg, sugar)));
            recipeRepository.save(recipe("Млинці з начинкою", "Тонкі млинці з солодкою або солоною начинкою.", "1. Приготувати тісто. 2. Випікати млинці. 3. Начинити за смаком.", 280, 30, "Легко", 4, "https://maximum.fm/uploads/media_news/2022/11/63807f4fb6d27515462410.jpg?w=1200&h=675&il&q=90&output=jpg", baking, author, Set.of(flour, egg, milk)));

            System.out.println("--- MongoDB: База даних успішно наповнена всіма рецептами! ---");
        };
    }

    private Recipe recipe(String title, String description, String steps, int calories, int prepTimeMinutes, String difficulty, int servings, String imageUrl, Category category, User author, Set<Ingredient> ingredients) {
        Recipe recipe = new Recipe(title, description, steps, calories, prepTimeMinutes, difficulty, servings, imageUrl, category, author);
        recipe.setIngredients(ingredients);
        return recipe;
    }

    private Ingredient ing(IngredientRepository repo, Map<String, Ingredient> map, String name) {
        return map.computeIfAbsent(name, n -> repo.save(new Ingredient(n)));
    }
}