package com.example.recipes.loader;

import com.example.recipes.config.AppProperties;
import com.example.recipes.entity.Recipe;
import com.example.recipes.repository.RecipeRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.Iterator;

@Component
public class DataLoader implements CommandLineRunner {
    private final RecipeRepository repo;
    private final AppProperties props;
    private final ResourceLoader resourceLoader;

    public DataLoader(RecipeRepository repo, AppProperties props, ResourceLoader resourceLoader) {
        this.repo = repo; this.props = props; this.resourceLoader = resourceLoader;
    }

    @Override
    public void run(String... args) throws Exception {
        if (!props.isLoadJsonOnStart()) return;
        if (repo.count() > 0) return;

        Resource res = resourceLoader.getResource(props.getJsonPath());
        if (!res.exists()) {
            System.out.println("US_recipes.json not found at " + props.getJsonPath());
            return;
        }
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream is = res.getInputStream()) {
            JsonNode root = mapper.readTree(is);
            if (root.isArray()) {
                for (JsonNode n : root) saveNode(n);
            } else if (root.isObject()) {
                Iterator<String> it = root.fieldNames();
                while (it.hasNext()) {
                    String key = it.next();
                    saveNode(root.get(key));
                }
            }
        }
        System.out.println("Loaded recipes: " + repo.count());
    }

    private void saveNode(JsonNode node) {
        try {
            Recipe r = new Recipe();
            r.setCuisine(asText(node, "cuisine"));
            r.setTitle(asText(node, "title"));
            r.setRating(asDouble(node, "rating"));
            r.setPrepTime(asInt(node, "prep_time"));
            r.setCookTime(asInt(node, "cook_time"));
            r.setTotalTime(asInt(node, "total_time"));
            r.setDescription(asText(node, "description"));
            r.setServes(asText(node, "serves"));

            JsonNode nutrients = node.get("nutrients");
            if (nutrients != null && !nutrients.isNull()) {
                r.setNutrients(nutrients.toString());
                r.setCalories(asDouble(nutrients, "calories"));
            }
            if (r.getTitle() != null) repo.save(r);
        } catch (Exception ignore) { }
    }

    private String asText(JsonNode n, String field) {
        JsonNode v = n.get(field);
        if (v == null || v.isNull()) return null;
        String s = v.asText();
        if (s.equalsIgnoreCase("NaN") || s.equalsIgnoreCase("null") || s.isBlank()) return null;
        return s;
    }

    private Double asDouble(JsonNode n, String field) {
        JsonNode v = n.get(field);
        if (v == null || v.isNull()) return null;
        if (v.isNumber()) {
            double d = v.asDouble();
            if (Double.isNaN(d)) return null; else return d;
        }
        String s = v.asText();
        if (s == null) return null;
        s = s.trim();
        if (s.equalsIgnoreCase("NaN") || s.isEmpty()) return null;
        try { return Double.valueOf(s); } catch (Exception e) { return null; }
    }

    private Integer asInt(JsonNode n, String field) {
        JsonNode v = n.get(field);
        if (v == null || v.isNull()) return null;
        if (v.isNumber()) {
            return v.asInt();
        }
        String s = v.asText();
        if (s == null) return null;
        s = s.trim();
        if (s.equalsIgnoreCase("NaN") || s.isEmpty()) return null;
        try { return (int)Math.round(Double.parseDouble(s)); } catch (Exception e) { return null; }
    }
}
