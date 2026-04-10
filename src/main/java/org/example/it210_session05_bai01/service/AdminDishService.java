package org.example.it210_session05_bai01.service;

import org.example.it210_session05_bai01.model.entity.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class AdminDishService {
    private final List<Dish> dishes = new ArrayList<>(Arrays.asList(
            new Dish(1, "Phở bò Kobe", 150000.0, true),
            new Dish(2, "Cơm rang dưa bò", 55000.0, false),
            new Dish(3, "Trà đá chanh sả", 15000.0, true)
    ));

    public List<Dish> findAll() {
        return dishes;
    }

    public Dish findById(Integer id) {
        for (Dish dish : dishes) {
            if (dish.getId().equals(id)) {
                return dish;
            }
        }
        return null;
    }
}