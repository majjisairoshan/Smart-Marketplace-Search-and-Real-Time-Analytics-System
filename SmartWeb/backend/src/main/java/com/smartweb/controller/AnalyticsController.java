package com.smartweb.controller;

import com.smartweb.service.AnalyticsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/analytics")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000", "http://127.0.0.1:5173"})
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> status() {
        return ResponseEntity.ok(analyticsService.systemStatus());
    }

    @PostMapping("/init")
    public ResponseEntity<Map<String, Object>> init() {
        analyticsService.initialiseFromCatalogue();
        return ResponseEntity.ok(analyticsService.systemStatus());
    }

    // Session 2
    @GetMapping("/access-patterns")
    public ResponseEntity<Map<String, Object>> accessPatterns(
            @RequestParam(defaultValue = "Laptops") String category,
            @RequestParam(defaultValue = "60000") BigDecimal maxPrice) {
        return ResponseEntity.ok(analyticsService.compareAccessPatterns(category, maxPrice));
    }

    // Session 3
    @GetMapping("/event-buffer")
    public ResponseEntity<Map<String, Object>> eventBuffer() {
        return ResponseEntity.ok(analyticsService.eventBufferStats());
    }

    @PostMapping("/event-buffer/append")
    public ResponseEntity<Map<String, Object>> appendEvents(@RequestParam(defaultValue = "10") int count) {
        return ResponseEntity.ok(analyticsService.appendEvents(count));
    }

    // Session 4
    @GetMapping("/fingerprint/check")
    public ResponseEntity<Map<String, Object>> fingerprintCheck(@RequestParam String text) {
        return ResponseEntity.ok(analyticsService.checkFingerprintDuplicate(text));
    }

    @GetMapping("/fingerprint/collision-demo")
    public ResponseEntity<Map<String, Object>> fingerprintCollision() {
        return ResponseEntity.ok(analyticsService.fingerprintDemoCollision());
    }

    // Session 5/6
    @GetMapping("/profile")
    public ResponseEntity<Map<String, Object>> profile(
            @RequestParam(defaultValue = "Laptops") String category,
            @RequestParam(defaultValue = "60000") BigDecimal maxPrice) {
        return ResponseEntity.ok(analyticsService.profileBaseline(category, maxPrice));
    }

    // Session 7
    @GetMapping("/sales/range")
    public ResponseEntity<Map<String, Object>> salesRange(
            @RequestParam int left,
            @RequestParam int right) {
        return ResponseEntity.ok(analyticsService.rangeSalesQuery(left, right));
    }

    @PostMapping("/inventory/range-add")
    public ResponseEntity<Map<String, Object>> inventoryRangeAdd(
            @RequestParam int left,
            @RequestParam int right,
            @RequestParam long delta) {
        return ResponseEntity.ok(analyticsService.inventoryRangeAdd(left, right, delta));
    }

    @GetMapping("/inventory/range-sum")
    public ResponseEntity<Map<String, Object>> inventoryRangeSum(
            @RequestParam int left,
            @RequestParam int right) {
        return ResponseEntity.ok(analyticsService.inventoryRangeSum(left, right));
    }

    // Session 8
    @PostMapping("/versions/update")
    public ResponseEntity<Map<String, Object>> createVersion(
            @RequestParam int productKey,
            @RequestParam long stock) {
        return ResponseEntity.ok(analyticsService.createStockVersion(productKey, stock));
    }

    @GetMapping("/versions/query")
    public ResponseEntity<Map<String, Object>> queryVersion(
            @RequestParam int version,
            @RequestParam int productKey) {
        return ResponseEntity.ok(analyticsService.queryHistoricalStock(version, productKey));
    }

    // Session 9/10
    @GetMapping("/substring")
    public ResponseEntity<Map<String, Object>> substring(@RequestParam String pattern) {
        return ResponseEntity.ok(analyticsService.substringSearch(pattern));
    }

    // Session 11
    @GetMapping("/category/path")
    public ResponseEntity<Map<String, Object>> categoryPath(@RequestParam String category) {
        return ResponseEntity.ok(analyticsService.categoryPathAggregate(category));
    }

    @PostMapping("/category/move")
    public ResponseEntity<Map<String, Object>> moveCategory(
            @RequestParam String category,
            @RequestParam(required = false) String newParent) {
        return ResponseEntity.ok(analyticsService.moveCategory(category, newParent));
    }

    // Session 12
    @PostMapping("/offline/distinct")
    public ResponseEntity<Map<String, Object>> offlineDistinct(@RequestBody List<List<Integer>> ranges) {
        List<int[]> r = new ArrayList<>();
        for (List<Integer> pair : ranges) {
            if (pair.size() >= 2) r.add(new int[]{pair.get(0), pair.get(1)});
        }
        return ResponseEntity.ok(analyticsService.offlineDistinctQueries(r));
    }
}
