package org.skypro.skyshop.service;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BasketServiceTest {

    @Mock
    private ProductBasket productBasket;

    @Mock
    private StorageService storageService;

    @InjectMocks
    private BasketService basketService;

    @Test
    void addProductWhenProductDoesNotExist() {
        UUID invalidId = UUID.randomUUID();
        when(storageService.getProductById(invalidId)).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> basketService.addProduct(invalidId));
        verify(productBasket, never()).addProduct(invalidId);
    }

    @Test
    void addProductWhenProductExists() {
        UUID existingId = UUID.randomUUID();
        Product product = new SimpleProduct(existingId, "Test Product", 100);
        when(storageService.getProductById(existingId)).thenReturn(Optional.of(product));
        basketService.addProduct(existingId);
        verify(productBasket, times(1)).addProduct(existingId);
    }

    @Test
    void getUserBasketWhenBasketIsEmpty() {
        when(productBasket.getItems()).thenReturn(Collections.emptyMap());
        UserBasket userBasket = basketService.getUserBasket();
        assertNotNull(userBasket);
        assertThat(userBasket.getItems()).isEmpty();
        assertThat(userBasket.getTotal()).isZero();
    }

    @Test
    void getUserBasketWhenBasketHasItems() {
        UUID id1 = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();

        Product product1 = new SimpleProduct(id1, "Product 1", 100);
        Product product2 = new SimpleProduct(id2, "Product 2", 50);

        Map<UUID, Integer> basketItems = new HashMap<>();
        basketItems.put(id1, 2);
        basketItems.put(id2, 3); // Total = 350
        when(productBasket.getItems()).thenReturn(basketItems);
        when(storageService.getProductById(id1)).thenReturn(Optional.of(product1));
        when(storageService.getProductById(id2)).thenReturn(Optional.of(product2));
        UserBasket userBasket = basketService.getUserBasket();
        assertThat(userBasket.getItems()).hasSize(2);
        assertEquals(350, userBasket.getTotal());
        verify(storageService, times(1)).getProductById(id1);
        verify(storageService, times(1)).getProductById(id2);
    }

    @Test
    void getUserBasketWhenBasketHasItemButProductMissingInStorage() {
        UUID missingId = UUID.randomUUID();
        Map<UUID, Integer> basketItems = new HashMap<>();
        basketItems.put(missingId, 1);
        when(productBasket.getItems()).thenReturn(basketItems);
        when(storageService.getProductById(missingId)).thenReturn(Optional.empty());
        assertThrows(NoSuchElementException.class, () -> basketService.getUserBasket());
    }
}