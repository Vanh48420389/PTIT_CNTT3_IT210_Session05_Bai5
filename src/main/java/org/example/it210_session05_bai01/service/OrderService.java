package org.example.it210_session05_bai01.service;

import org.example.it210_session05_bai01.model.dto.OrderReceipt;
import org.example.it210_session05_bai01.model.entity.Dish;
import org.example.it210_session05_bai01.reponsitory.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public OrderReceipt processCheckout(Integer dishId, int quantity) {
        Dish dish = repository.findById(dishId);

        if (dish == null) {
            throw new IllegalArgumentException("Món ăn không tồn tại trong hệ thống!");
        }

        double subTotal = dish.getPrice() * quantity;
        double vatTax = subTotal * 0.1;
        double finalTotal = subTotal + vatTax;

        return new OrderReceipt(dish, quantity, subTotal, vatTax, finalTotal);
    }
}
