package org.skypro.skyshop.service;

import org.skypro.skyshop.model.basket.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class BasketService {
    private final ProductBasket productBasket;
    private final StorageService storageService;

    @Autowired
    public BasketService(ProductBasket productBasket, StorageService storageService) {
        this.productBasket = productBasket;
        this.storageService = storageService;
    }

    public void addProduct(UUID id) {
        // Проверка существования товара и выброс исключения через orElseThrow
        storageService.getProductById(id)
                .orElseThrow(() -> new IllegalArgumentException("Продукт с id " + id + " не найден"));

        productBasket.addProduct(id);
    }

    public UserBasket getUserBasket() {
        Map<UUID, Integer> basketMap = productBasket.getItems();

        // Преобразование Map в List<BasketItem> с помощью Stream API
        List<BasketItem> items = basketMap.entrySet().stream()
                .map(entry -> new BasketItem(
                        storageService.getProductById(entry.getKey()).orElseThrow(),
                        entry.getValue()))
                .collect(Collectors.toList());

        return new UserBasket(items);
    }
}