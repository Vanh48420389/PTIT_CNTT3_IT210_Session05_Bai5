package org.example.it210_session05_bai01.controller;

import org.example.it210_session05_bai01.model.entity.Dish;
import org.example.it210_session05_bai01.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/bai2")
public class DishController {

    private final DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping("/dishes")
    public String showDishList(Model model) {
        List<Dish> dishes = dishService.getDishes();


        model.addAttribute("dishes", dishes);
        return "dish-list";
    }
}
