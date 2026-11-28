package com.smartweb.config;

import com.smartweb.model.Product;
import com.smartweb.service.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProductService productService;

    public DataLoader(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public void run(String... args) {
        if (productService.getCatalogueSize() > 0) {
            return;
        }

        List<Product> products = new ArrayList<>();

        // 20 hand-trace friendly product records (Session 1 fixture)
        products.add(create("Dell Inspiron 15", "Lightweight laptop for programming, 16GB RAM, 512GB SSD, Intel i5", "Laptops", 54999, 12, "Mumbai", "https://picsum.photos/seed/dell1/400/300"));
        products.add(create("HP Pavilion Aero", "Ultra lightweight laptop, AMD Ryzen 5, perfect for coding and travel", "Laptops", 58990, 8, "Delhi", "https://picsum.photos/seed/hp1/400/300"));
        products.add(create("Lenovo IdeaPad Slim 3", "Budget programming laptop, 8GB RAM, 256GB SSD", "Laptops", 42990, 15, "Bangalore", "https://picsum.photos/seed/lenovo1/400/300"));
        products.add(create("ASUS VivoBook 15", "Thin and light, Intel i3, good for students and light programming", "Laptops", 38990, 20, "Chennai", "https://picsum.photos/seed/asus1/400/300"));
        products.add(create("MacBook Air M1", "Premium lightweight laptop, excellent for development", "Laptops", 79990, 5, "Mumbai", "https://picsum.photos/seed/mac1/400/300"));
        products.add(create("Acer Aspire 5", "Solid programming machine, 16GB RAM, RTX graphics option", "Laptops", 56990, 10, "Hyderabad", "https://picsum.photos/seed/acer1/400/300"));
        products.add(create("MSI Modern 14", "Creator focused lightweight laptop under 1.5kg", "Laptops", 62990, 6, "Pune", "https://picsum.photos/seed/msi1/400/300"));
        products.add(create("Samsung Galaxy Book2", "Sleek design, good battery, suitable for coding on the go", "Laptops", 59990, 7, "Kolkata", "https://picsum.photos/seed/samsung1/400/300"));
        products.add(create("Lenovo ThinkPad E14", "Business grade, durable, excellent keyboard for long coding sessions", "Laptops", 67990, 4, "Delhi", "https://picsum.photos/seed/thinkpad1/400/300"));
        products.add(create("HP Victus 15", "Gaming + programming hybrid, higher power draw", "Laptops", 71990, 9, "Bangalore", "https://picsum.photos/seed/victus1/400/300"));

        // Non-laptop items for category filtering tests
        products.add(create("iPhone 14", "Latest smartphone with A15 chip", "Mobiles", 69990, 25, "Mumbai", "https://picsum.photos/seed/iphone1/400/300"));
        products.add(create("Samsung Galaxy S23", "Flagship Android phone", "Mobiles", 64990, 18, "Delhi", "https://picsum.photos/seed/s23/400/300"));
        products.add(create("OnePlus Nord CE 3", "Mid-range performance phone", "Mobiles", 24990, 30, "Chennai", "https://picsum.photos/seed/oneplus1/400/300"));
        products.add(create("Sony WH-1000XM5", "Noise cancelling headphones", "Audio", 29990, 14, "Bangalore", "https://picsum.photos/seed/sony1/400/300"));
        products.add(create("Logitech MX Master 3S", "Ergonomic mouse for productivity", "Accessories", 8990, 40, "Pune", "https://picsum.photos/seed/logi1/400/300"));
        products.add(create("Mechanical Keyboard Keychron K8", "Hot-swappable mechanical keyboard", "Accessories", 7990, 22, "Hyderabad", "https://picsum.photos/seed/key1/400/300"));
        products.add(create("Dell 27 inch Monitor", "4K IPS monitor for coding", "Monitors", 24990, 11, "Mumbai", "https://picsum.photos/seed/monitor1/400/300"));
        products.add(create("Xiaomi 14", "Compact flagship phone", "Mobiles", 54990, 16, "Delhi", "https://picsum.photos/seed/xiaomi1/400/300"));
        products.add(create("Bose QuietComfort Ultra", "Premium ANC earbuds", "Audio", 27990, 9, "Kolkata", "https://picsum.photos/seed/bose1/400/300"));
        products.add(create("Anker PowerCore 20000", "High capacity power bank", "Accessories", 3490, 50, "Chennai", "https://picsum.photos/seed/anker1/400/300"));

        productService.saveAll(products);
        System.out.println("SmartWeb: Loaded " + products.size() + " baseline product records.");
    }

    private Product create(String title, String desc, String category, double price, int stock, String location, String image) {
        Product p = new Product(title, desc, category, BigDecimal.valueOf(price), stock);
        p.setLocation(location);
        p.setImageUrl(image);
        return p;
    }
}
