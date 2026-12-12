
package com.smartweb.config;

import com.smartweb.model.Product;
import com.smartweb.service.AnalyticsService;
import com.smartweb.service.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProductService productService;
    private final AnalyticsService analyticsService;

    public DataLoader(ProductService productService, AnalyticsService analyticsService) {
        this.productService = productService;
        this.analyticsService = analyticsService;
    }

    @Override
    public void run(String... args) {

        if (productService.getCatalogueSize() == 0) {

            List<Product> products = new ArrayList<>();

            // ==================== LAPTOPS ====================

            products.add(create(
                    "Dell Inspiron 15",
                    "Lightweight laptop for programming, 16GB RAM, 512GB SSD, Intel i5",
                    "Laptops", 54999, 12, "Mumbai",
                    "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?auto=format&fit=crop&w=600&q=85"
            ));

            products.add(create(
                    "HP Pavilion Aero",
                    "Ultra lightweight laptop, AMD Ryzen 5, perfect for coding and travel",
                    "Laptops", 58990, 8, "Delhi",
                    "https://images.unsplash.com/photo-1588872657578-7efd1f1555ed?auto=format&fit=crop&w=600&q=85"
            ));

            products.add(create(
                    "Lenovo IdeaPad Slim 3",
                    "Budget programming laptop, 8GB RAM, 256GB SSD",
                    "Laptops", 42990, 15, "Bangalore",
                    "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?auto=format&fit=crop&w=600&q=85"
            ));

            products.add(create(
                    "ASUS VivoBook 15",
                    "Thin and light, Intel i3, good for students and light programming",
                    "Laptops", 38990, 20, "Chennai",
                    "https://images.unsplash.com/photo-1588872657578-7efd1f1555ed?auto=format&fit=crop&w=600&q=85"
            ));

            products.add(create(
                    "MacBook Air M1",
                    "Premium lightweight laptop, excellent for development",
                    "Laptops", 79990, 5, "Mumbai",
                    "https://images.unsplash.com/photo-1517336714731-489689fd1ca8?auto=format&fit=crop&w=600&q=85"
            ));

            products.add(create(
                    "Acer Aspire 5",
                    "Solid programming machine, 16GB RAM, RTX graphics option",
                    "Laptops", 56990, 10, "Hyderabad",
                    "https://images.unsplash.com/photo-1593642632823-8f785ba67e45?auto=format&fit=crop&w=600&q=85"
            ));

            products.add(create(
                    "MSI Modern 14",
                    "Creator focused lightweight laptop under 1.5kg",
                    "Laptops", 62990, 6, "Pune",
                    "https://images.unsplash.com/photo-1593642634367-d91a135587b5?auto=format&fit=crop&w=600&q=85"
            ));

            products.add(create(
                    "Samsung Galaxy Book2",
                    "Sleek design, good battery, suitable for coding on the go",
                    "Laptops", 59990, 7, "Kolkata",
                    "https://images.unsplash.com/photo-1588872657578-7efd1f1555ed?auto=format&fit=crop&w=600&q=85"
            ));

            products.add(create(
                    "Lenovo ThinkPad E14",
                    "Business grade, durable, excellent keyboard for long coding sessions",
                    "Laptops", 67990, 4, "Delhi",
                    "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?auto=format&fit=crop&w=600&q=85"
            ));

            products.add(create(
                    "HP Victus 15",
                    "Gaming + programming hybrid, higher power draw",
                    "Laptops", 71990, 9, "Bangalore",
                    "https://images.unsplash.com/photo-1593642632823-8f785ba67e45?auto=format&fit=crop&w=600&q=85"
            ));

            // ==================== SMARTPHONES ====================

            products.add(create(
                    "iPhone 14",
                    "Latest smartphone with A15 chip",
                    "Mobiles", 69990, 25, "Mumbai",
                    "https://images.unsplash.com/photo-1592899677977-9c10ca588bbd?auto=format&fit=crop&w=600&q=85"
            ));

            products.add(create(
                    "Samsung Galaxy S23",
                    "Flagship Android phone",
                    "Mobiles", 64990, 18, "Delhi",
                    "https://images.unsplash.com/photo-1511707221634-5f897ff02aa9?auto=format&fit=crop&w=600&q=85"
            ));

            products.add(create(
                    "OnePlus Nord CE 3",
                    "Mid-range performance phone",
                    "Mobiles", 24990, 30, "Chennai",
                    "https://images.unsplash.com/photo-1598327105666-5b89351aff97?auto=format&fit=crop&w=600&q=85"
            ));

            // ==================== AUDIO ====================

            products.add(create(
                    "Sony WH-1000XM5",
                    "Noise cancelling headphones",
                    "Audio", 29990, 14, "Bangalore",
                    "https://images.unsplash.com/photo-1546435770-a3e426bf472b?auto=format&fit=crop&w=600&q=85"
            ));

            // ==================== ACCESSORIES ====================

            products.add(create(
                    "Logitech MX Master 3S",
                    "Ergonomic mouse for productivity",
                    "Accessories", 8990, 40, "Pune",
                    "https://images.unsplash.com/photo-1527814050087-3793815479db?auto=format&fit=crop&w=600&q=85"
            ));

            products.add(create(
                    "Mechanical Keyboard Keychron K8",
                    "Hot-swappable mechanical keyboard",
                    "Accessories", 7990, 22, "Hyderabad",
                    "https://images.unsplash.com/photo-1587829741301-dc798b83add3?auto=format&fit=crop&w=600&q=85"
            ));

            // ==================== MONITORS ====================

            products.add(create(
                    "Dell 27 inch Monitor",
                    "4K IPS monitor for coding",
                    "Monitors", 24990, 11, "Mumbai",
                    "https://images.unsplash.com/photo-1527443224154-c4a3942d3acf?auto=format&fit=crop&w=600&q=85"
            ));

            // ==================== MORE SMARTPHONES ====================

            products.add(create(
                    "Xiaomi 14",
                    "Compact flagship phone",
                    "Mobiles", 54990, 16, "Delhi",
                    "https://images.unsplash.com/photo-1592899677977-9c10ca588bbd?auto=format&fit=crop&w=600&q=85"
            ));

            // ==================== PREMIUM AUDIO ====================

            products.add(create(
                    "Bose QuietComfort Ultra",
                    "Premium ANC earbuds",
                    "Audio", 27990, 9, "Kolkata",
                    "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&w=600&q=85"
            ));

            // ==================== POWER BANK ====================

            products.add(create(
                    "Anker PowerCore 20000",
                    "High capacity power bank",
                    "Accessories", 3490, 50, "Chennai",
                    "https://images.unsplash.com/photo-1609592806596-4d6b5b1e8c4f?auto=format&fit=crop&w=600&q=85"
            ));

            // Save all products
            productService.saveAll(products);

            System.out.println(
                    "Smart Marketplace: Loaded " + products.size()
                            + " baseline product records."
            );
        }

        // Initialise analytics structures (Sessions 2–12)
        analyticsService.initialiseFromCatalogue();

        System.out.println(
                "Smart Marketplace Search and Real-Time Analytics System: analytics structures ready."
        );
    }

    private Product create(
            String title,
            String desc,
            String category,
            double price,
            int stock,
            String location,
            String image
    ) {

        Product p = new Product(
                title,
                desc,
                category,
                BigDecimal.valueOf(price),
                stock
        );

        p.setLocation(location);
        p.setImageUrl(image);

        return p;
    }
}
