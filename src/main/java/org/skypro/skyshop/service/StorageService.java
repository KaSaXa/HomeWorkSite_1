package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.Optional;
import java.util.prefs.AbstractPreferences;

@Service
public class StorageService {
    private final Map<UUID, Product> productMap = new HashMap<>();
    private final Map<UUID, Article> articleMap = new HashMap<>();

    public StorageService() {
        initTestData();
    }
    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(productMap.get(id));
    }
    private void initTestData() {
        // Продукты
        productMap.put(UUID.randomUUID(), new SimpleProduct(UUID.randomUUID(), "Хлеб", 50));
        productMap.put(UUID.randomUUID(), new DiscountedProduct(UUID.randomUUID(), "Сыр", 200, 20));
        productMap.put(UUID.randomUUID(), new FixPriceProduct(UUID.randomUUID(), "Кружка"));
        productMap.put(UUID.randomUUID(), new DiscountedProduct(UUID.randomUUID(), "Кофе", 500, 10));
        productMap.put(UUID.randomUUID(), new SimpleProduct(UUID.randomUUID(), "Молоко", 80));


        // Статьи
        articleMap.put(UUID.randomUUID(), new Article(UUID.randomUUID(), "Как выбрать хлеб",
                "Обращайте внимание на состав и срок годности."));
        articleMap.put(UUID.randomUUID(), new Article(UUID.randomUUID(), "Всё о сыре",
                "Сыр бывает твёрдый, мягкий и рассольный."));
    }

    public Collection<Product> getAllProducts() {
        return productMap.values();
    }

    public Collection<Article> getAllArticles() {
        return articleMap.values();
    }

    // Метод для объединения всех Searchable
    public Collection<Searchable> getAllSearchables() {
        List<Searchable> all = new ArrayList<>();
        all.addAll(productMap.values());
        all.addAll(articleMap.values());
        return all;
    }
}