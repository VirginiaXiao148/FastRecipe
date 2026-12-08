package com.food.fastrecipe.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "recipes")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Recipe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private int preparationTime;
    private int cookingTime;
    private int servings;
    private String difficulty;
    private String instructions;
    private String category;
    private String imageUrl;
}