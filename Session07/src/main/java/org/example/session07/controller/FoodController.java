package org.example.session07.controller;


import org.example.session07.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/food")
public class FoodController {
    private static List<Food> foodList = new ArrayList<>();

    @ModelAttribute("categories")
    public List<String> categories() {
        return List.of("Khai vị", "Món chính", "Đồ uống", "Tráng miệng");
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("food", new Food());
        return "Ex3/food-add";
    }

    @GetMapping("/food/add")
    public String showAddForm(){
        return "Ex3/food-add";
    }

    @PostMapping("/add")
    public String saveFood(@ModelAttribute Food food, @RequestParam("image") MultipartFile file,
                           Model model) throws IOException {
        if(file.isEmpty()){
            model.addAttribute("error", "Vui lòng chọn ảnh");
            return "Ex3/food-add";
        }


        String fileName = file.getOriginalFilename();
        if (!fileName.endsWith(".jpg") &&
                !fileName.endsWith(".png") &&
                !fileName.endsWith(".jpeg")) {

            model.addAttribute("error", "Chỉ chấp nhận file ảnh (jpg, png, jpeg)");
            return "Ex3/food-add";
        }
        if (food.getPrice() < 0) {
            model.addAttribute("error", "Giá phải >= 0");
            return "Ex3/food-add";
        }

        // ✅ 4. Lưu file
        String uploadDir = System.getProperty("user.dir") + "/src/main/resources/static/images/";
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        File dest = new File(uploadDir, fileName);
        file.transferTo(dest);
        String filePath = dest.getAbsolutePath();

        food.setImagePath(filePath);

        foodList.add(food);

        System.out.println("=== NEW FOOD ===");
        System.out.println(food);
        System.out.println("TOTAL: " + foodList.size());

        model.addAttribute("success", "Thêm thành công!");

        return "Ex3/food-add";



    }
}
