package org.skypro.skyshop.model.product;

import java.util.UUID;

public class SimpleProduct extends Product {
    private final double price;

    public SimpleProduct(UUID id, String name, double price) {
        super(id, name);
        this.price = price;
    }


    @Override
    public double getPrice() { return price; }

    @Override
    public boolean isSpecial() { return false; }
}