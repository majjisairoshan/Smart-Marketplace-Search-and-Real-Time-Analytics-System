package com.smartweb.algo;

import com.smartweb.model.Product;

import java.math.BigDecimal;
import java.util.*;

/**
 * Contiguous vs indirect access comparison and branch / SIMD notes.
 * Session 2 – hardware performance bottlenecks.
 */
public class HardwareAwareScan {

    public static class ScanResult {
        public final List<Product> products;
        public final long comparisons;
        public final long durationNs;
        public final String accessPattern;
        public final Map<String, Object> hardwareNotes;

        public ScanResult(List<Product> products, long comparisons, long durationNs,
                          String accessPattern, Map<String, Object> hardwareNotes) {
            this.products = products;
            this.comparisons = comparisons;
            this.durationNs = durationNs;
            this.accessPattern = accessPattern;
            this.hardwareNotes = hardwareNotes;
        }
    }

    /** Contiguous sequential scan over product array. */
    public ScanResult contiguousScan(List<Product> catalogue, String category, BigDecimal maxPrice) {
        long start = System.nanoTime();
        long comparisons = 0;
        List<Product> results = new ArrayList<>();
        for (Product p : catalogue) {
            comparisons++;
            if (p.getCategory() != null && p.getCategory().equalsIgnoreCase(category)) {
                comparisons++;
                if (p.getPrice() != null && p.getPrice().compareTo(maxPrice) <= 0) {
                    comparisons++;
                    if (p.isInStock()) results.add(p);
                }
            }
        }
        long duration = System.nanoTime() - start;
        Map<String, Object> notes = new LinkedHashMap<>();
        notes.put("cache", "Sequential access exploits spatial locality; prefetchers help.");
        notes.put("branchPrediction", "Category filter is branch-heavy; sorted-by-category layout would improve prediction.");
        notes.put("SIMD", "Price comparison is SIMD-friendly if layout is SoA; current AoS limits auto-vectorisation.");
        notes.put("NUMA", "Single-socket assumed; remote NUMA access would inflate latency for large catalogues.");
        return new ScanResult(results, comparisons, duration, "contiguous", notes);
    }

    /** Indirect (pointer-chasing) scan via index array – simulates scattered access. */
    public ScanResult indirectScan(List<Product> catalogue, int[] indices, String category, BigDecimal maxPrice) {
        long start = System.nanoTime();
        long comparisons = 0;
        List<Product> results = new ArrayList<>();
        for (int idx : indices) {
            if (idx < 0 || idx >= catalogue.size()) continue;
            Product p = catalogue.get(idx);
            comparisons++;
            if (p.getCategory() != null && p.getCategory().equalsIgnoreCase(category)) {
                comparisons++;
                if (p.getPrice() != null && p.getPrice().compareTo(maxPrice) <= 0) {
                    comparisons++;
                    if (p.isInStock()) results.add(p);
                }
            }
        }
        long duration = System.nanoTime() - start;
        Map<String, Object> notes = new LinkedHashMap<>();
        notes.put("cache", "Scattered indices cause cache misses; TLB pressure rises.");
        notes.put("branchPrediction", "Same branch structure; misses dominate elapsed time.");
        notes.put("SIMD", "Indirect loads defeat most SIMD opportunities.");
        notes.put("observation", "Equal operation counts can produce different elapsed times due to memory hierarchy.");
        return new ScanResult(results, comparisons, duration, "indirect", notes);
    }

    /** Build a randomised permutation of indices for scattered access. */
    public static int[] randomIndices(int n, long seed) {
        int[] idx = new int[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Random rng = new Random(seed);
        for (int i = n - 1; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            int t = idx[i];
            idx[i] = idx[j];
            idx[j] = t;
        }
        return idx;
    }
}
