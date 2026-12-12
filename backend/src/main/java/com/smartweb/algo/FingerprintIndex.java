package com.smartweb.algo;

import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.zip.CRC32;

/**
 * Fingerprint-based duplicate candidate detection.
 * Session 4 – expected complexity and fingerprints.
 */
public class FingerprintIndex {
    private final Map<Long, List<String>> buckets = new HashMap<>();
    private final int fingerprintBits; // effective width for collision demos

    public FingerprintIndex(int fingerprintBits) {
        this.fingerprintBits = Math.max(4, Math.min(32, fingerprintBits));
    }

    public FingerprintIndex() {
        this(32);
    }

    private long fingerprint(String text) {
        CRC32 crc = new CRC32();
        crc.update(text.getBytes(StandardCharsets.UTF_8));
        long full = crc.getValue();
        if (fingerprintBits >= 32) return full;
        long mask = (1L << fingerprintBits) - 1;
        return full & mask;
    }

    public void add(String text) {
        long fp = fingerprint(text);
        buckets.computeIfAbsent(fp, k -> new ArrayList<>()).add(text);
    }

    /**
     * Returns candidate duplicates (same fingerprint) that are not equal.
     * Demonstrates that matching fingerprint does not prove equality.
     */
    public Map<String, Object> checkDuplicate(String text) {
        long fp = fingerprint(text);
        List<String> candidates = buckets.getOrDefault(fp, List.of());
        List<String> exactMatches = new ArrayList<>();
        List<String> collisions = new ArrayList<>();
        for (String c : candidates) {
            if (c.equals(text)) exactMatches.add(c);
            else collisions.add(c);
        }
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("fingerprint", fp);
        result.put("fingerprintBits", fingerprintBits);
        result.put("candidateCount", candidates.size());
        result.put("exactMatches", exactMatches.size());
        result.put("collisions", collisions);
        result.put("isExactDuplicate", !exactMatches.isEmpty());
        result.put("note", "A matching fingerprint is only a candidate; exact string comparison is required.");
        return result;
    }

    public int size() {
        return buckets.values().stream().mapToInt(List::size).sum();
    }

    public int bucketCount() {
        return buckets.size();
    }
}
