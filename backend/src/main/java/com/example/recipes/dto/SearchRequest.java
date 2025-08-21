package com.example.recipes.dto;

public class SearchRequest {
    private String calories;
    private String title;
    private String cuisine;
    private String total_time;
    private String rating;

    public String getCalories() { return calories; }
    public void setCalories(String calories) { this.calories = calories; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCuisine() { return cuisine; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }

    public String getTotal_time() { return total_time; }
    public void setTotal_time(String total_time) { this.total_time = total_time; }

    public String getRating() { return rating; }
    public void setRating(String rating) { this.rating = rating; }
}
