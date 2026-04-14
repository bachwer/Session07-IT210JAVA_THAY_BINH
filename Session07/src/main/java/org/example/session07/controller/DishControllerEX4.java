package org.example.session07.controller;

import org.example.session07.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
@Controller
@RequestMapping("/food04")
public class DishControllerEX4 {

    private static final List<Food> foodList = new ArrayList<>();

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("food", new Food());
        return "Ex4/food-add";
    }

    @PostMapping("/save")
    public String saveFood(@ModelAttribute Food food,
                           @RequestParam("image") MultipartFile file,
                           RedirectAttributes redirect) {

        // validate file
        if (file.isEmpty()) {
            redirect.addFlashAttribute("error", "Chưa chọn ảnh");
            return "redirect:/food04/add";
        }

        String originalName = file.getOriginalFilename();

        if (originalName == null ||
                (!originalName.toLowerCase().endsWith(".jpg") &&
                        !originalName.toLowerCase().endsWith(".png") &&
                        !originalName.toLowerCase().endsWith(".jpeg"))) {

            redirect.addFlashAttribute("error", "File phải là ảnh");
            return "redirect:/food04/add";
        }

        // validate price
        if (food.getPrice() < 0) {
            redirect.addFlashAttribute("error", "Giá phải >= 0");
            return "redirect:/food04/add";
        }

        try {
            // folder Media
            String uploadDir = System.getProperty("user.dir") + "/Media/";

            File dir = new File(uploadDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            // rename file
            String newFileName = UUID.randomUUID() + "_" + originalName;

            File dest = new File(uploadDir + newFileName);
            file.transferTo(dest);

            // ❗ CHỈ lưu tên file (KHÔNG lưu full path)
            food.setImagePath(newFileName);

            foodList.add(food);

            System.out.println(food);
            System.out.println("TOTAL: " + foodList.size());

            redirect.addFlashAttribute("food", food);

            return "redirect:/food04/detail";

        } catch (IOException e) {
            e.printStackTrace();
            redirect.addFlashAttribute("error", "Upload lỗi");
            return "redirect:/food04/add";
        }
    }

    @GetMapping("/detail")
    public String detail(@ModelAttribute("food") Food food, Model model) {
        if ((food == null || food.getName() == null) && !foodList.isEmpty()) {
            food = foodList.get(foodList.size() - 1);
        }

        if (food == null || food.getName() == null) {
            return "redirect:/food04/add";
        }

        String uploadDir = System.getProperty("user.dir") + "/Media/";
        File mediaFolder = new File(uploadDir);
        List<String> images = new ArrayList<>();

        if (mediaFolder.exists() && mediaFolder.isDirectory()) {
            String[] files = mediaFolder.list((dir, name) -> {
                String lower = name.toLowerCase();
                return lower.endsWith(".jpg") || lower.endsWith(".jpeg") || lower.endsWith(".png");
            });

            if (files != null) {
                images = Arrays.asList(files);
            }
        }

        model.addAttribute("food", food);
        model.addAttribute("images", images);
        return "Ex4/food-detail";
    }
}