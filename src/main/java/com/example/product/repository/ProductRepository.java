
package com.example.product.repository;

import com.example.product.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductRepository {

    private final List<Product> products = new ArrayList<>();

    public ProductRepository() {

        products.add(Product.newBuilder()
                .setProductId(1)
                .setName("Laptop")
                .setDescription("Gaming Laptop")
                .setPrice(25000.0)
                .setAvailable(true)
                .setCategory("Electronics")
                .setRating(4.8f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(2)
                .setName("Smartphone")
                .setDescription("Android Smartphone")
                .setPrice(15000.0)
                .setAvailable(true)
                .setCategory("Electronics")
                .setRating(4.5f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(3)
                .setName("Headphones")
                .setDescription("Wireless Bluetooth Headphones")
                .setPrice(2500.0)
                .setAvailable(false)
                .setCategory("Electronics")
                .setRating(4.3f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(4)
                .setName("Clean Code")
                .setDescription("A Handbook of Agile Software Craftsmanship")
                .setPrice(450.0)
                .setAvailable(true)
                .setCategory("Books")
                .setRating(4.9f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(5)
                .setName("Design Patterns")
                .setDescription("Elements of Reusable Object-Oriented Software")
                .setPrice(550.0)
                .setAvailable(false)
                .setCategory("Books")
                .setRating(4.7f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(6)
                .setName("Coffee Machine")
                .setDescription("Automatic Coffee Machine")
                .setPrice(3500.0)
                .setAvailable(true)
                .setCategory("Home")
                .setRating(4.6f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(7)
                .setName("Backpack")
                .setDescription("Waterproof Travel Backpack")
                .setPrice(1200.0)
                .setAvailable(true)
                .setCategory("Accessories")
                .setRating(4.4f)
                .build());

    }

    // Find product by ID
    public Optional<Product> findById(int productId) {

        return products.stream()
                .filter(product -> product.getProductId() == productId)
                .findFirst();
    }

    // Return all products
    public List<Product> findAll() {

        return new ArrayList<>(products);
    }

    // Return only available products
    public List<Product> findAvailable() {

        return products.stream()
                .filter(Product::getAvailable)
                .toList();
    }
}
