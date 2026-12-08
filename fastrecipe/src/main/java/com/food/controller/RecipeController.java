package com.food.controller;

import java.util.List;

import com.food.fastrecipe.model.Recipe;
import com.food.fastrecipe.service.RecipeService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {

    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @GetMapping
    public ResponseEntity<List<Recipe>> getAllRecipes() {
        return ResponseEntity.ok(recipeService.findAll());
    }

    @PostMapping
    public ResponseEntity<Recipe> createRecipe(@RequestBody Recipe recipe) {
        Recipe savedRecipe = recipeService.saveRecipe(recipe);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRecipe);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Recipe> updateRecipe(@PathVariable Long id, @RequestBody Recipe recipe) {
        recipe.setId(id);
        Recipe updatedRecipe = recipeService.saveRecipe(recipe);
        return ResponseEntity.ok(updatedRecipe);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteRecipe(@RequestBody Recipe recipe) {
        recipeService.deleteRecipe(recipe);
        return ResponseEntity.noContent().build();
    }

}
