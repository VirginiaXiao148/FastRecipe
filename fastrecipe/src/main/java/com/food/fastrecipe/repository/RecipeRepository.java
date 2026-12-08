package com.food.fastrecipe.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.food.fastrecipe.model.Recipe;


public interface RecipeRepository extends JpaRepository<Recipe, Long>{
    List<Recipe> findByCookingTime(int cookingTime);
    List<Recipe> findByTitleContaining(String title);
    List<Recipe> findByDifficulty(String difficulty);
    List<Recipe> findByIngredient(String ingredient);
}
