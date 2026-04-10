package org.example.it210_session05_bai01.controller;

import org.example.it210_session05_bai01.model.entity.Dish;
import org.example.it210_session05_bai01.service.AdminDishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/bai3")
public class AdminDishController {
    private final AdminDishService adminDishService;

    public AdminDishController(AdminDishService adminDishService) {
        this.adminDishService = adminDishService;
    }

    @GetMapping("/dishes")
    public String listDishes(Model model) {
        model.addAttribute("dishes", adminDishService.findAll());
        return "bai3-dish-list";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Integer id, Model model, RedirectAttributes redirectAttributes) {
        Dish dish = adminDishService.findById(id);

        if (dish == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy món ăn yêu cầu!");
            return "redirect:/bai3/dishes";
        }

        model.addAttribute("dish", dish);
        return "edit-dish";
    }
}
