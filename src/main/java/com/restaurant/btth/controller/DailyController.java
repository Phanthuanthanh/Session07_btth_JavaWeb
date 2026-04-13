package com.restaurant.btth.controller;

import com.restaurant.btth.model.DailyDishDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/daily")
public class DailyController {

    @ModelAttribute("categories")
    public List<String> getCategories() {
        return Arrays.asList("Điểm tâm", "Bữa trưa", "Ăn vặt", "Đồ uống");
    }

    @GetMapping("/form")
    public String showForm(Model model) {
        if (!model.containsAttribute("dailyDish")) {
            model.addAttribute("dailyDish", new DailyDishDTO());
        }
        return "daily-special";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute DailyDishDTO dailyDish,
                       @RequestParam(value = "bannerFile", required = false) MultipartFile bannerFile,
                       RedirectAttributes redirectAttributes,
                       Model model) {

        if (bannerFile == null || bannerFile.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Chưa chọn ảnh");
            redirectAttributes.addFlashAttribute("dailyDish", dailyDish);
            return "redirect:/daily/form";
        }

        if (dailyDish.getName() == null || dailyDish.getName().trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Tên món không được để trống");
            redirectAttributes.addFlashAttribute("dailyDish", dailyDish);
            return "redirect:/daily/form";
        }

        if (dailyDish.getCategory() == null || dailyDish.getCategory().trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Danh mục không được để trống");
            redirectAttributes.addFlashAttribute("dailyDish", dailyDish);
            return "redirect:/daily/form";
        }

        dailyDish.setBannerFile(bannerFile);

        System.out.println("Đã nhận món: " + dailyDish.getName() + " - Upload ảnh thành công");

        model.addAttribute("dailyDish", dailyDish);
        model.addAttribute("fileName", bannerFile.getOriginalFilename());

        return "success";
    }
}

