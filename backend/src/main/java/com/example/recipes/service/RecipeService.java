package com.example.recipes.service;

import com.example.recipes.dto.SearchRequest;
import com.example.recipes.entity.Recipe;
import com.example.recipes.repository.RecipeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {
    private final RecipeRepository repo;

    public RecipeService(RecipeRepository repo) { this.repo = repo; }

    public Page<Recipe> getRecipes(int page, int limit) {
        Pageable pageable = PageRequest.of(page - 1, limit, Sort.by(Sort.Direction.DESC, "rating"));
        return repo.findAll(pageable);
    }

    public List<Recipe> search(SearchRequest req) {
        Specification<Recipe> spec = Specification.where(null);

        if (req.getTitle() != null && !req.getTitle().isBlank()) {
            String like = "%" + req.getTitle().trim() + "%";
            spec = spec.and((root, q, cb) -> cb.like(cb.lower(root.get("title")), like.toLowerCase()));
        }
        if (req.getCuisine() != null && !req.getCuisine().isBlank()) {
            spec = spec.and((root, q, cb) -> cb.equal(cb.lower(root.get("cuisine")), req.getCuisine().toLowerCase()));
        }
        if (req.getRating() != null && !req.getRating().isBlank()) {
            OpValue rv = parseOp(req.getRating());
            if (rv != null) {
                spec = spec.and((root, q, cb) -> switch (rv.op) {
                    case LTE -> cb.lessThanOrEqualTo(root.get("rating"), rv.valueDouble());
                    case GTE -> cb.greaterThanOrEqualTo(root.get("rating"), rv.valueDouble());
                    case EQ  -> cb.equal(root.get("rating"), rv.valueDouble());
                });
            }
        }
        if (req.getTotal_time() != null && !req.getTotal_time().isBlank()) {
            OpValue tv = parseOp(req.getTotal_time());
            if (tv != null) {
                spec = spec.and((root, q, cb) -> switch (tv.op) {
                    case LTE -> cb.lessThanOrEqualTo(root.get("totalTime"), tv.valueInt());
                    case GTE -> cb.greaterThanOrEqualTo(root.get("totalTime"), tv.valueInt());
                    case EQ  -> cb.equal(root.get("totalTime"), tv.valueInt());
                });
            }
        }
        if (req.getCalories() != null && !req.getCalories().isBlank()) {
            OpValue cv = parseOp(req.getCalories());
            if (cv != null) {
                spec = spec.and((root, q, cb) -> switch (cv.op) {
                    case LTE -> cb.lessThanOrEqualTo(root.get("calories"), cv.valueDouble());
                    case GTE -> cb.greaterThanOrEqualTo(root.get("calories"), cv.valueDouble());
                    case EQ  -> cb.equal(root.get("calories"), cv.valueDouble());
                });
            }
        }

        return repo.findAll(spec, Sort.by(Sort.Direction.DESC, "rating"));
    }

    private OpValue parseOp(String raw) {
        String s = raw.trim().replaceAll("\s+", "");
        Op op;
        String num;
        if (s.startsWith(">=")) { op = Op.GTE; num = s.substring(2); }
        else if (s.startsWith("<=")) { op = Op.LTE; num = s.substring(2); }
        else if (s.startsWith("=")) { op = Op.EQ; num = s.substring(1); }
        else if (s.startsWith(">")) { op = Op.GTE; num = s.substring(1); }
        else if (s.startsWith("<")) { op = Op.LTE; num = s.substring(1); }
        else { op = Op.EQ; num = s; }
        try { return new OpValue(op, num); } catch (Exception e) { return null; }
    }

    enum Op { LTE, GTE, EQ }
    record OpValue(Op op, String raw) {
        Double valueDouble() { return Double.valueOf(raw); }
        Integer valueInt() { return Integer.valueOf(raw); }
    }
}
