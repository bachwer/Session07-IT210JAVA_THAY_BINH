package org.example.session07.service;


import org.example.session07.model.RestaurantProfile;
import org.springframework.stereotype.Service;

@Service
public class RestaurantService {

    private RestaurantProfile currentProfile = new RestaurantProfile();

    public RestaurantProfile getProfile(){
        return currentProfile;
    }

    public void updateProfile(RestaurantProfile profile){
        this.currentProfile = profile;

        System.out.println("=== SAVED DATA ===");
        System.out.println("Name: " + profile.getRestaurantName());
        System.out.println("Phone: " + profile.getPhone());
        System.out.println("Active: " + profile.isActive());
    }

}
