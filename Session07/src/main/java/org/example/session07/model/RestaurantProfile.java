package org.example.session07.model;

public class RestaurantProfile {
    private String restaurantName;
    private String phone;
    private boolean active;

    public RestaurantProfile(String restaurantName, String phone, boolean active) {
        this.restaurantName = restaurantName;
        this.phone = phone;
        this.active = active;
    }

    public RestaurantProfile() {
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isActive() {
        return active;
    }
}
