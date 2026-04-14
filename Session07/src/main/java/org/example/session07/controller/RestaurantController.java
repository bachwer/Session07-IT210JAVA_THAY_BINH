package org.example.session07.controller;



import org.example.session07.model.RestaurantProfile;
import org.example.session07.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/restaurant")
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;


    @GetMapping("/profile")
    public String showForm(Model model){
        model.addAttribute("restaurantProfile", restaurantService.getProfile());
        return "profile";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("restaurantProfile") RestaurantProfile restaurantProfile) {
        restaurantService.updateProfile(restaurantProfile);
        return "result";
    }



}
