package org.skypro.skyshop.model.basket;

import java.util.*;

public class UserBasket {
    private final List<BasketItem> items;
    private final int total;

    public UserBasket(List<BasketItem> items) {
        this.items = items;
        // Вычисление общей стоимости с помощью Stream API
        this.total = items.stream()
                .mapToInt(item -> item.getProduct().getPrice() * item.getCount())
                .sum();
    }

    public List<BasketItem> getItems() {
        return items;
    }

    public int getTotal() {
        return total;
    }
}