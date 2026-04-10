package org.example.it210_session05_bai01.controller;

import org.example.it210_session05_bai01.model.dto.OrderReceipt;
import org.example.it210_session05_bai01.model.entity.Dish;
import org.example.it210_session05_bai01.reponsitory.OrderRepository;
import org.example.it210_session05_bai01.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bai5")
public class OrderController {
    private final OrderService orderService;
    private final OrderRepository orderRepository;

    public OrderController(OrderService orderService, OrderRepository orderRepository) {
        this.orderService = orderService;
        this.orderRepository = orderRepository;
    }

    @GetMapping("/order/{id}")
    public String showOrderForm(@PathVariable("id") Integer id, Model model) {
        Dish dish = orderRepository.findById(id);
        if (dish == null) throw new IllegalArgumentException("Món ăn không tồn tại!");

        model.addAttribute("dish", dish);
        return "bai5-order-form";
    }

    @PostMapping("/checkout")
    public String processCheckout(@RequestParam("dishId") Integer dishId,
                                  @RequestParam("quantity") Integer quantity,
                                  Model model) {
        OrderReceipt receipt = orderService.processCheckout(dishId, quantity);
        model.addAttribute("receipt", receipt);
        return "bai5-order-success";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String handleError(IllegalArgumentException ex, Model model) {
        model.addAttribute("errorMsg", ex.getMessage());
        return "error-page";
    }
}
