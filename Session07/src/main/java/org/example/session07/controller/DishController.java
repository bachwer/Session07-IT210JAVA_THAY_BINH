package org.example.session07.controller;

import org.example.session07.model.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
@RequestMapping("/dish")
public class DishController {


    private final List<Dish> dishes = new ArrayList<>();
    private Long idCounter = 1L;


    @ModelAttribute("categories")
    public List<String> categories() {
        return List.of("Món chính", "Đồ uống", "Tráng miệng", "Topping");
    }


    @GetMapping("/add")
    public String showAdd(Model model) {
        model.addAttribute("dish", new Dish());
        return "Ex2/add";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Dish dish) {
        dish.setId(idCounter++);
        dishes.add(dish);
        return "redirect:/dish/list";
    }


    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("dishes", dishes);
        return "Ex2/list";
    }


    @GetMapping("/edit/{id}")
    public String showEdit(@PathVariable Long id, Model model) {
        Dish dish = dishes.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst()
                .orElse(null);

        model.addAttribute("dish", dish);
        return "Ex2/edit";
    }

    @PostMapping("/edit")
    public String update(@ModelAttribute Dish dish) {
        for (Dish d : dishes) {
            if (d.getId().equals(dish.getId())) {
                d.setName(dish.getName());
                d.setCategory(dish.getCategory());
            }
        }
        return "redirect:/dish/list";
    }

    // ================= DELETE =================

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        dishes.removeIf(d -> d.getId().equals(id));
        return "redirect:/dish/list";
    }

    // ================= SEARCH =================

    @GetMapping("/search")
    public String search(@RequestParam(required = false) String category, Model model) {

        List<Dish> result;

        if (category == null || category.isEmpty()) {
            result = dishes;
        } else {
            result = dishes.stream()
                    .filter(d -> d.getCategory().equals(category))
                    .toList();
        }

        model.addAttribute("dishes", result);
        return "Ex2/search";
    }
}