package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.*;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;

    public StorageService() {
        this.products = new HashMap<>();
        this.articles = new HashMap<>();
        initData();
    }

    private void initData() {
        addProduct(new SimpleProduct(UUID.randomUUID(), "Waffle", 100));
        addProduct(new SimpleProduct(UUID.randomUUID(), "Corn", 70));
        addProduct(new SimpleProduct(UUID.randomUUID(), "Lamb", 666));
        addProduct(new SimpleProduct(UUID.randomUUID(), "I'm a Sheep. Don't mind the dot", 1337));
        // Перетасую потом на первое место айди
        addProduct(new FixPriceProduct("Simple knife (unawakened)", UUID.randomUUID())); // here
        addProduct(new DiscountedProduct("Potato", 90, 20, UUID.randomUUID())); // here
        addProduct(new SimpleProduct(UUID.randomUUID(), "minus", 8));

        addArticle(new Article(UUID.randomUUID(), "SR lyrics", "頬を刺す朝の山手通り|煙草の空き箱を捨てる|今日もまた足の踏み場は無い|小部屋が孤独を甘やかす"));
        addArticle(new Article(UUID.randomUUID(), "Ludonarrative Dissonance in Bioshock (Clint Hocking)", "...Bioshock seems to suffer from a powerful dissonance between what it is about as a game, and what it is about as a story..."));
        addArticle(new Article(UUID.randomUUID(), "Сандроне в Genshin Impact", "...По механике усиленной атаки и стилю в сражении она схожа с судьёй Нёвиллетом и является первым героем, играющим от новых Звёздных реакций, которые станут метой в Снежной..."));
        addArticle(new Article(UUID.randomUUID(), "minus eight", "i am sheep"));
    }

    private void addProduct(Product product) {
        products.put(product.getId(), product);
    }

    private void addArticle(Article article) {
        articles.put(article.getId(), article);
    }

    public Collection<Product> getAllProducts() {
        return products.values();
    }

    public Collection<Article> getAllArticles() {
        return articles.values();
    }

    public Collection<Searchable> getAllSearchables() {
        Collection<Searchable> searchables = new ArrayList<>();
        searchables.addAll(products.values());
        searchables.addAll(articles.values());
        return searchables;
    }

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }

}