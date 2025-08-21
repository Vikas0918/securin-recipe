package com.example.recipes.controller;

import com.example.recipes.dto.PageResponse;
import com.example.recipes.dto.SearchRequest;
import com.example.recipes.entity.Recipe;
import com.example.recipes.service.RecipeService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {
    private final RecipeService service;

    public RecipeController(RecipeService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<PageResponse<Recipe>> getAll(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit) {
        Page<Recipe> p = service.getRecipes(page, limit);
        return ResponseEntity.ok(new PageResponse<>(page, limit, p.getTotalElements(), p.getContent()));
    }

    @GetMapping("/search")
    public ResponseEntity<?> search(
            @RequestParam(required = false) String calories,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String cuisine,
            @RequestParam(required = false, name = "total_time") String totalTime,
            @RequestParam(required = false) String rating) {
        SearchRequest req = new SearchRequest();
        req.setCalories(calories);
        req.setTitle(title);
        req.setCuisine(cuisine);
        req.setTotal_time(totalTime);
        req.setRating(rating);
        List<Recipe> data = service.search(req);
        return ResponseEntity.ok(java.util.Map.of("data", data));
    }
}
