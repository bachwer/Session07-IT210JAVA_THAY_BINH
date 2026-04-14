package org.example.session07.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(){
        return "index";
    }
    @GetMapping("/ex2")
    public String ex2Home() {
        return "ex2";
    }

    @GetMapping("/exercise/{id}")
    public String showExercise(@PathVariable int id, Model model) {
        if (id == 1) {
            return "redirect:/restaurant/profile";
        }

        if (id == 2){
            return "redirect:/ex2";
        }

        if (id == 3){
            return "redirect:/food/add";
        }
        if (id == 4){
            return "redirect:/food04/add";
        }

        if (id == 5) {
            return "redirect:/combo/add";
        }

        if (id < 1 || id > 6) {
            return "redirect:/";
        }

        model.addAttribute("id", id);
        return "exercise";
    }

}
