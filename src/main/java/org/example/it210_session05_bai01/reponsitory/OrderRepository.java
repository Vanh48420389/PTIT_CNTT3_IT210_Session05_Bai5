package org.example.it210_session05_bai01.reponsitory;

import org.example.it210_session05_bai01.model.entity.Dish;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public class OrderRepository {
    private final List<Dish> database = Arrays.asList(
            new Dish(1, "Pizza Hải Sản", 200000.0, true),
            new Dish(2, "Burger Bò Tảng", 85000.0, true)
    );

    public Dish findById(Integer id) {
        return database.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
