package com.food.fastrecipe.service;

import java.util.List;

import com.food.fastrecipe.model.Recipe;
import com.food.fastrecipe.repository.RecipeRepository;

public class RecipeService {

    private RecipeRepository recipeRepository;

    public RecipeService(RecipeRepository recipeRepository){
        this.recipeRepository = recipeRepository;     
    }

    public List<Recipe> findAll(){
        return recipeRepository.findAll();
    }

    public Recipe saveRecipe(Recipe recipe){
        return recipeRepository.save(recipe);
    }

    public void deleteRecipe(Recipe recipe){
        recipeRepository.delete(recipe);
    }

    

}
