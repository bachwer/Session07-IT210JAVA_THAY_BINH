package org.example.session07.model;


public class Dish {
    private Long id;
    private String name;
    private String category;

    public Dish() {}

    public Dish(Long id, String name, String category) {
        this.id = id;
        this.name = name;
        this.category = category;
    }

    // getter setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}