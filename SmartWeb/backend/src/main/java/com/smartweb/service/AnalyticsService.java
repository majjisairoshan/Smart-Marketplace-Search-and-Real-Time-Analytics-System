package com.smartweb.service;

import com.smartweb.algo.FingerprintIndex;
import com.smartweb.algo.HardwareAwareScan;
import com.smartweb.model.Product;
import com.smartweb.model.SaleEvent;
import com.smartweb.structure.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * Central service implementing Sessions 2–12 capabilities for the
 * Smart Marketplace Search and Real-Time Analytics System.
 */
@Service
public class AnalyticsService {

    private final ProductService productService;

    // Session 3 – event buffer
    private final DoublingBuffer<SaleEvent> eventBuffer = new DoublingBuffer<>();

    // Session 4 – fingerprints
    private final FingerprintIndex fingerprintIndex = new FingerprintIndex(16); // narrow for demos

    // Session 7 – daily sales aggregates
    private FenwickTree dailySalesFenwick;
    private LazySegmentTree inventorySegment;
    private long[] dailySalesRaw;
    private long[] inventoryRaw;

    // Session 8 – persistent versions of stock totals
    private final PersistentTree persistentStock = new PersistentTree();

    // Session 9/10 – description index
    private SuffixArray suffixArray;
    private SuffixAutomaton suffixAutomaton;
    private String corpusText = "";
    private final Map<Integer, Long> suffixPosToProduct = new HashMap<>();

    // Session 11 – simple category tree (parent map)
    private final Map<String, String> categoryParent = new LinkedHashMap<>();
    private final Map<String, Long> categoryValue = new HashMap<>();

    // Session 12 – offline event product ids
    private int[] viewEventProductIds = new int[0];

    private final AtomicInteger salesDays = new AtomicInteger(0);

    public AnalyticsService(ProductService productService) {
        this.productService = productService;
    }

    /** Initialise derived structures after catalogue load. */
    public synchronized void initialiseFromCatalogue() {
        List<Product> products = productService.getAllProducts();

        // Fingerprints
        for (Product p : products) {
            if (p.getDescription() != null) {
                fingerprintIndex.add(p.getDescription());
            }
        }

        // Daily sales simulation: 30 days
        int days = 30;
        dailySalesRaw = new long[days];
        Random rng = new Random(42);
        for (int d = 0; d < days; d++) {
            dailySalesRaw[d] = 5000 + rng.nextInt(15000);
            eventBuffer.append(new SaleEvent(d, 1 + rng.nextInt(Math.max(1, products.size())),
                    BigDecimal.valueOf(dailySalesRaw[d]), 1 + rng.nextInt(5),
                    LocalDate.now().minusDays(days - d)));
        }
        dailySalesFenwick = new FenwickTree(dailySalesRaw);
        salesDays.set(days);

        // Inventory segment tree (per-product stock)
        inventoryRaw = new long[Math.max(1, products.size())];
        for (int i = 0; i < products.size(); i++) {
            inventoryRaw[i] = products.get(i).getStock() != null ? products.get(i).getStock() : 0;
        }
        inventorySegment = new LazySegmentTree(inventoryRaw);

        // Persistent stock versions
        for (int i = 0; i < products.size(); i++) {
            persistentStock.update(persistentStock.currentVersion(),
                    products.get(i).getId().intValue(), inventoryRaw[i]);
        }

        // Suffix structures over concatenated descriptions with separators
        StringBuilder sb = new StringBuilder();
        suffixPosToProduct.clear();
        for (Product p : products) {
            int start = sb.length();
            String desc = (p.getTitle() + " " + (p.getDescription() == null ? "" : p.getDescription())).toLowerCase();
            sb.append(desc);
            for (int i = 0; i < desc.length(); i++) {
                suffixPosToProduct.put(start + i, p.getId());
            }
            sb.append('\u0001'); // unique separator
        }
        corpusText = sb.toString();
        suffixArray = new SuffixArray(corpusText);
        suffixAutomaton = new SuffixAutomaton(corpusText);

        // Category hierarchy
        categoryParent.clear();
        categoryValue.clear();
        categoryParent.put("Electronics", null);
        categoryParent.put("Laptops", "Electronics");
        categoryParent.put("Mobiles", "Electronics");
        categoryParent.put("Audio", "Electronics");
        categoryParent.put("Monitors", "Electronics");
        categoryParent.put("Accessories", "Electronics");
        for (Product p : products) {
            categoryValue.merge(p.getCategory(), p.getPrice() != null ? p.getPrice().longValue() : 0L, Long::sum);
        }

        // View events for Mo's algorithm (product id sequence)
        viewEventProductIds = new int[200];
        for (int i = 0; i < viewEventProductIds.length; i++) {
            viewEventProductIds[i] = 1 + rng.nextInt(Math.max(1, products.size()));
        }
    }

    // ---------- Session 2: Hardware-aware scan ----------
    public Map<String, Object> compareAccessPatterns(String category, BigDecimal maxPrice) {
        List<Product> catalogue = productService.getAllProducts();
        HardwareAwareScan scanner = new HardwareAwareScan();
        HardwareAwareScan.ScanResult contig = scanner.contiguousScan(catalogue, category, maxPrice);
        int[] indices = HardwareAwareScan.randomIndices(catalogue.size(), 12345L);
        HardwareAwareScan.ScanResult indirect = scanner.indirectScan(catalogue, indices, category, maxPrice);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("contiguous", Map.of(
                "resultsCount", contig.products.size(),
                "comparisons", contig.comparisons,
                "durationNs", contig.durationNs,
                "durationMs", contig.durationNs / 1e6,
                "notes", contig.hardwareNotes
        ));
        result.put("indirect", Map.of(
                "resultsCount", indirect.products.size(),
                "comparisons", indirect.comparisons,
                "durationNs", indirect.durationNs,
                "durationMs", indirect.durationNs / 1e6,
                "notes", indirect.hardwareNotes
        ));
        result.put("observation",
                "Equal operation counts may produce different elapsed times due to cache hierarchy and branch prediction.");
        return result;
    }

    // ---------- Session 3: Amortised buffer ----------
    public Map<String, Object> eventBufferStats() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("size", eventBuffer.size());
        m.put("capacity", eventBuffer.capacity());
        m.put("totalCopies", eventBuffer.getTotalCopies());
        m.put("amortisedCost", eventBuffer.amortisedCostAccounting());
        m.put("growthLog", eventBuffer.getGrowthLog());
        m.put("explanation",
                "Accounting: each append pays 3 credits (1 for itself, 2 for future copies). " +
                "Potential Φ ≈ 2*size − capacity. Expensive resize is offset by prior cheap appends → O(1) amortised.");
        return m;
    }

    public Map<String, Object> appendEvents(int count) {
        Random rng = new Random();
        for (int i = 0; i < count; i++) {
            eventBuffer.append(new SaleEvent(
                    salesDays.getAndIncrement(),
                    1 + rng.nextInt(20),
                    BigDecimal.valueOf(1000 + rng.nextInt(9000)),
                    1,
                    LocalDate.now()));
        }
        return eventBufferStats();
    }

    // ---------- Session 4: Fingerprints ----------
    public Map<String, Object> checkFingerprintDuplicate(String text) {
        return fingerprintIndex.checkDuplicate(text);
    }

    public Map<String, Object> fingerprintDemoCollision() {
        // Force a tiny space to demonstrate collision
        FingerprintIndex tiny = new FingerprintIndex(4); // 16 buckets
        String a = "lightweight laptop for programming";
        String b = "premium noise cancelling headphones";
        tiny.add(a);
        Map<String, Object> check = tiny.checkDuplicate(b);
        Map<String, Object> result = new LinkedHashMap<>(check);
        result.put("demoStrings", List.of(a, b));
        result.put("lesson", "Matching fingerprint does not prove equality; always verify exact content.");
        return result;
    }

    // ---------- Session 5/6: Profiling & model choice ----------
    public Map<String, Object> profileBaseline(String category, BigDecimal maxPrice) {
        long t0 = System.nanoTime();
        Map<String, Object> search = productService.linearSearchInStockBelowPrice(category, maxPrice);
        long t1 = System.nanoTime();
        Map<String, Object> access = compareAccessPatterns(category, maxPrice);
        long t2 = System.nanoTime();

        Map<String, Object> profile = new LinkedHashMap<>();
        profile.put("linearSearchMs", (t1 - t0) / 1e6);
        profile.put("accessPatternCompareMs", (t2 - t1) / 1e6);
        profile.put("dominantCost", "Linear scan comparisons + memory traffic");
        profile.put("recommendation",
                "For N < ~10k and infrequent queries keep scan; beyond that introduce hashing / indexes.");
        profile.put("searchMetrics", search.get("metrics"));
        profile.put("accessComparison", access);
        return profile;
    }

    // ---------- Session 7: Fenwick & Lazy Segment ----------
    public Map<String, Object> rangeSalesQuery(int leftDay, int rightDay) {
        // 1-based for Fenwick
        int L = Math.max(1, leftDay + 1);
        int R = Math.min(dailySalesFenwick.size(), rightDay + 1);
        long sum = dailySalesFenwick.rangeSum(L, R);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("leftDay", leftDay);
        m.put("rightDay", rightDay);
        m.put("rangeSum", sum);
        m.put("structure", "FenwickTree");
        m.put("complexity", "O(log N) update / query");
        return m;
    }

    public Map<String, Object> inventoryRangeAdd(int left, int right, long delta) {
        inventorySegment.rangeAdd(left, right, delta);
        long sum = inventorySegment.rangeSum(left, right);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("left", left);
        m.put("right", right);
        m.put("delta", delta);
        m.put("newRangeSum", sum);
        m.put("structure", "LazySegmentTree");
        return m;
    }

    public Map<String, Object> inventoryRangeSum(int left, int right) {
        long sum = inventorySegment.rangeSum(left, right);
        return Map.of("left", left, "right", right, "sum", sum, "structure", "LazySegmentTree");
    }

    // ---------- Session 8: Persistent snapshots ----------
    public Map<String, Object> createStockVersion(int productKey, long newStock) {
        int ver = persistentStock.update(persistentStock.currentVersion(), productKey, newStock);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("newVersion", ver);
        m.put("productKey", productKey);
        m.put("newStock", newStock);
        m.put("totalVersions", persistentStock.versionCount());
        m.put("nodesInLatest", persistentStock.approximateNodes(ver));
        return m;
    }

    public Map<String, Object> queryHistoricalStock(int version, int productKey) {
        Long val = persistentStock.query(version, productKey);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("version", version);
        m.put("productKey", productKey);
        m.put("stock", val);
        m.put("versionSum", persistentStock.sumAll(version));
        return m;
    }

    // ---------- Session 9/10: Substring search ----------
    public Map<String, Object> substringSearch(String pattern) {
        if (suffixArray == null) initialiseFromCatalogue();
        String p = pattern.toLowerCase();
        List<Integer> positions = suffixArray.search(p);
        Set<Long> productIds = new LinkedHashSet<>();
        for (int pos : positions) {
            Long id = suffixPosToProduct.get(pos);
            if (id != null) productIds.add(id);
        }
        boolean autoContains = suffixAutomaton.contains(p);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("pattern", pattern);
        m.put("suffixArrayHits", positions.size());
        m.put("matchingProductIds", productIds);
        m.put("automatonContains", autoContains);
        m.put("automatonStates", suffixAutomaton.stateCount());
        m.put("automatonTransitions", suffixAutomaton.transitionCount());
        m.put("note", "Document separators prevent cross-record false matches.");
        return m;
    }

    // ---------- Session 11: Category path aggregates (simplified HLD-style) ----------
    public Map<String, Object> categoryPathAggregate(String category) {
        List<String> path = new ArrayList<>();
        String cur = category;
        long total = 0;
        Set<String> visited = new HashSet<>();
        while (cur != null && !visited.contains(cur)) {
            visited.add(cur);
            path.add(cur);
            total += categoryValue.getOrDefault(cur, 0L);
            cur = categoryParent.get(cur);
        }
        Collections.reverse(path);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("category", category);
        m.put("path", path);
        m.put("pathAggregate", total);
        m.put("note", "Static hierarchy; link-cut would be used if categories move frequently.");
        return m;
    }

    public Map<String, Object> moveCategory(String category, String newParent) {
        if (categoryParent.containsKey(category) && (newParent == null || categoryParent.containsKey(newParent))) {
            // simple cycle check
            String cur = newParent;
            while (cur != null) {
                if (cur.equals(category)) {
                    return Map.of("error", "Cycle detected; move rejected", "category", category, "newParent", newParent);
                }
                cur = categoryParent.get(cur);
            }
            categoryParent.put(category, newParent);
            return Map.of("status", "moved", "category", category, "newParent", newParent, "path", categoryPathAggregate(category));
        }
        return Map.of("error", "Unknown category or parent");
    }

    // ---------- Session 12: Mo's offline range-distinct ----------
    public Map<String, Object> offlineDistinctQueries(List<int[]> ranges) {
        if (viewEventProductIds.length == 0) initialiseFromCatalogue();
        List<MosAlgorithm.Query> queries = new ArrayList<>();
        for (int i = 0; i < ranges.size(); i++) {
            int[] r = ranges.get(i);
            queries.add(new MosAlgorithm.Query(i, r[0], r[1]));
        }
        MosAlgorithm mo = new MosAlgorithm(viewEventProductIds);
        long t0 = System.nanoTime();
        List<MosAlgorithm.Query> answered = mo.process(queries);
        long moTime = System.nanoTime() - t0;

        List<Map<String, Object>> results = new ArrayList<>();
        int matches = 0;
        for (MosAlgorithm.Query q : answered) {
            int naive = MosAlgorithm.naiveDistinct(viewEventProductIds, q.left, q.right);
            if (naive == q.answer) matches++;
            results.add(Map.of(
                    "id", q.id,
                    "left", q.left,
                    "right", q.right,
                    "distinct", q.answer,
                    "naiveCheck", naive
            ));
        }
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("eventArrayLength", viewEventProductIds.length);
        m.put("queryCount", ranges.size());
        m.put("moTimeNs", moTime);
        m.put("correctnessMatches", matches);
        m.put("results", results);
        m.put("explanation", "Mo's algorithm reorders offline queries to minimise window movement; " +
                "block size ≈ √N yields O((N+Q)√N · F) where F is add/remove cost.");
        return m;
    }

    public Map<String, Object> systemStatus() {
        Map<String, Object> status = new LinkedHashMap<>();
        status.put("title", "Smart Marketplace Search and Real-Time Analytics System");
        status.put("catalogueSize", productService.getCatalogueSize());
        status.put("eventBuffer", eventBufferStats());
        status.put("fingerprintEntries", fingerprintIndex.size());
        status.put("salesDays", salesDays.get());
        status.put("persistentVersions", persistentStock.versionCount());
        status.put("suffixAutomatonStates", suffixAutomaton != null ? suffixAutomaton.stateCount() : 0);
        status.put("categoryNodes", categoryParent.size());
        status.put("viewEvents", viewEventProductIds.length);
        status.put("modules", List.of(
                "M1: Catalogue ingestion & hardware-aware baseline",
                "M2: Exact range analytics, persistence, strings, categories",
                "M3: Offline / approximate ready (Mo's + structures)"
        ));
        return status;
    }
}
