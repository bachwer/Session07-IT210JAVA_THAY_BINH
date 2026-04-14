package org.example.session07.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.session07.model.Combo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/combo")
public class ComboController {

    private static final List<String> AVAILABLE_ITEMS = List.of(
            "Gà rán",
            "Khoai tây chiên",
            "Pizza mini",
            "Mì ý",
            "Salad",
            "Nước ngọt"
    );

    private static final List<Combo> comboList = new ArrayList<>();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @GetMapping("/add")
    public String showForm(Model model) {
        if (!model.containsAttribute("combo")) {
            model.addAttribute("combo", new Combo());
        }
        model.addAttribute("items", AVAILABLE_ITEMS);
        return "Ex5/combo-add";
    }

    @PostMapping("/save")
    public String saveCombo(@ModelAttribute Combo combo,
                            @RequestParam("banner") MultipartFile banner,
                            RedirectAttributes redirect) {

        if (combo.getItemList() == null || combo.getItemList().size() < 2) {
            redirect.addFlashAttribute("error", "Combo phải có ít nhất 2 món");
            redirect.addFlashAttribute("combo", combo);
            return "redirect:/combo/add";
        }

        if (banner.isEmpty()) {
            redirect.addFlashAttribute("error", "Vui lòng chọn banner");
            redirect.addFlashAttribute("combo", combo);
            return "redirect:/combo/add";
        }

        try {
            String uploadDir = System.getProperty("user.dir") + "/Media/";
            File dir = new File(uploadDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String originalName = banner.getOriginalFilename();
            String safeOriginalName = originalName == null ? "banner.bin" : originalName;
            String newFileName = UUID.randomUUID() + "_" + safeOriginalName;
            File dest = new File(uploadDir + newFileName);
            banner.transferTo(dest);

            combo.setBannerPath(newFileName);
            comboList.add(combo);

            printComboAsJson(combo);

            redirect.addFlashAttribute("combo", combo);
            return "redirect:/combo/detail";
        } catch (IOException e) {
            redirect.addFlashAttribute("error", "Upload banner thất bại");
            redirect.addFlashAttribute("combo", combo);
            return "redirect:/combo/add";
        }
    }

    @GetMapping("/detail")
    public String showDetail(@ModelAttribute("combo") Combo combo, Model model) {
        if ((combo == null || combo.getName() == null) && !comboList.isEmpty()) {
            combo = comboList.get(comboList.size() - 1);
        }

        if (combo == null || combo.getName() == null) {
            return "redirect:/combo/add";
        }

        model.addAttribute("combo", combo);
        model.addAttribute("allCombos", comboList);
        return "Ex5/combo-detail";
    }

    private void printComboAsJson(Combo combo) {
        try {
            String json = objectMapper.writeValueAsString(combo);
            System.out.println("=== NEW COMBO JSON ===");
            System.out.println(json);
        } catch (JsonProcessingException e) {
            System.out.println("Khong the convert combo sang JSON");
        }
    }
}
