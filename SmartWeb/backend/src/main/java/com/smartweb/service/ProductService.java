package com.smartweb.service;

import com.smartweb.model.Product;
import com.smartweb.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Baseline metrics for evaluation & reproducibility (Session 1)
    private final AtomicLong totalScans = new AtomicLong(0);
    private final AtomicLong totalComparisons = new AtomicLong(0);
    private final List<Map<String, Object>> scanLogs = Collections.synchronizedList(new ArrayList<>());

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Baseline exact linear catalogue scan.
     * Finds all in-stock products in a category below a price limit.
     * Records operation counts for RAM / external-memory style analysis.
     */
    public Map<String, Object> linearSearchInStockBelowPrice(String category, BigDecimal maxPrice) {
        long startTime = System.nanoTime();
        long comparisons = 0;
        long blockReadsSimulated = 0; // simulate external memory: every 10 products = 1 block
        List<Product> results = new ArrayList<>();

        List<Product> catalogue = productRepository.findAll();
        int catalogueSize = catalogue.size();

        for (int i = 0; i < catalogueSize; i++) {
            Product p = catalogue.get(i);
            comparisons++; // category check
            if (p.getCategory() != null && p.getCategory().equalsIgnoreCase(category)) {
                comparisons++; // price check
                if (p.getPrice() != null && p.getPrice().compareTo(maxPrice) <= 0) {
                    comparisons++; // stock check
                    if (p.isInStock()) {
                        results.add(p);
                    }
                }
            }
            if ((i + 1) % 10 == 0) {
                blockReadsSimulated++;
            }
        }
        if (catalogueSize % 10 != 0) {
            blockReadsSimulated++;
        }

        long endTime = System.nanoTime();
        long durationNs = endTime - startTime;

        totalScans.incrementAndGet();
        totalComparisons.addAndGet(comparisons);

        Map<String, Object> metrics = new LinkedHashMap<>();
        metrics.put("algorithm", "Linear Catalogue Scan (Baseline)");
        metrics.put("catalogueSize", catalogueSize);
        metrics.put("comparisons", comparisons);
        metrics.put("blockTransfersSimulated", blockReadsSimulated);
        metrics.put("resultsCount", results.size());
        metrics.put("durationNs", durationNs);
        metrics.put("durationMs", durationNs / 1_000_000.0);
        metrics.put("assumptions", Map.of(
                "RAM_model", "Each product examination counts as O(1) operation",
                "External_memory", "Block size = 10 products; sequential scan transfers ceil(N/10) blocks",
                "Parallel_work_span", "Work = O(N), Span = O(N) under sequential execution; ideal PRAM would allow O(log N) span with enough processors"
        ));

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("products", results);
        response.put("metrics", metrics);
        response.put("query", Map.of("category", category, "maxPrice", maxPrice));

        // Keep last 50 scan logs for reproducibility
        if (scanLogs.size() >= 50) {
            scanLogs.remove(0);
        }
        scanLogs.add(Map.of(
                "timestamp", System.currentTimeMillis(),
                "category", category,
                "maxPrice", maxPrice,
                "resultsCount", results.size(),
                "comparisons", comparisons,
                "catalogueSize", catalogueSize
        ));

        return response;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    @Transactional
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Transactional
    public List<Product> saveAll(List<Product> products) {
        return productRepository.saveAll(products);
    }

    public Map<String, Object> getBaselineMetrics() {
        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("totalScansPerformed", totalScans.get());
        summary.put("totalComparisons", totalComparisons.get());
        summary.put("recentScanLogs", new ArrayList<>(scanLogs));
        summary.put("note", "These metrics support evaluation and reproducibility for the baseline linear scan.");
        return summary;
    }

    public long getCatalogueSize() {
        return productRepository.count();
    }
}
