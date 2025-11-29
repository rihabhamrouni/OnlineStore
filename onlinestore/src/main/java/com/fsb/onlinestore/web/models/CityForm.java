package com.fsb.onlinestore.web.models;


import jakarta.validation.constraints.NotBlank;

public class CityForm {

    @NotBlank(message = "Name is required")
    private String name;
    
    private boolean capital;

    public CityForm() {
    }

    // Constructor with all fields
    public CityForm(String name, boolean capital) {
        this.name = name;
        this.capital = capital;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isCapital() {
        return capital;
    }

    public void setCapital(boolean capital) {
        this.capital = capital;
    }

    // toString()
    @Override
    public String toString() {
        return "CityForm{" +
                "name='" + name + '\'' +
                ", capital=" + capital +
                '}';
    }
}