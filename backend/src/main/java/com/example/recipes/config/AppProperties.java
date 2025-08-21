package com.example.recipes.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "app")
public class AppProperties {
    private boolean loadJsonOnStart = true;
    private String jsonPath = "classpath:US_recipes.json";

    public boolean isLoadJsonOnStart() { return loadJsonOnStart; }
    public void setLoadJsonOnStart(boolean loadJsonOnStart) { this.loadJsonOnStart = loadJsonOnStart; }

    public String getJsonPath() { return jsonPath; }
    public void setJsonPath(String jsonPath) { this.jsonPath = jsonPath; }
}
