package org.example.it210_session05_bai01.model.dto;

import org.example.it210_session05_bai01.model.entity.Dish;

public class OrderReceipt {
    private Dish dish;
    private int quantity;
    private double subTotal;
    private double vatTax;
    private double finalTotal;

    public Dish getDish() {
        return dish;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSubTotal() {
        return subTotal;
    }

    public double getVatTax() {
        return vatTax;
    }

    public double getFinalTotal() {
        return finalTotal;
    }

    public OrderReceipt(Dish dish, int quantity, double subTotal, double vatTax, double finalTotal) {
        this.dish = dish;
        this.quantity = quantity;
        this.subTotal = subTotal;
        this.vatTax = vatTax;
        this.finalTotal = finalTotal;
    }

    public void setDish(Dish dish) {
        this.dish = dish;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }

    public void setVatTax(double vatTax) {
        this.vatTax = vatTax;
    }

    public void setFinalTotal(double finalTotal) {
        this.finalTotal = finalTotal;
    }
}
