package com.smartweb.structure;

import java.util.*;

/**
 * Suffix array + LCP for substring search over product descriptions.
 * Session 9 – suffix arrays and longest common prefixes.
 */
public class SuffixArray {
    private final String text;
    private final int[] sa;
    private final int[] lcp;
    private final int[] rank;

    public SuffixArray(String text) {
        this.text = text == null ? "" : text;
        int n = this.text.length();
        this.sa = new int[n];
        this.rank = new int[n];
        this.lcp = new int[Math.max(0, n - 1)];
        if (n > 0) {
            buildSA();
            buildLCP();
        }
    }

    private void buildSA() {
        int n = text.length();
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) order[i] = i;
        Arrays.sort(order, (a, b) -> Character.compare(text.charAt(a), text.charAt(b)));
        for (int i = 0; i < n; i++) sa[i] = order[i];

        int[] classes = new int[n];
        classes[sa[0]] = 0;
        for (int i = 1; i < n; i++) {
            classes[sa[i]] = classes[sa[i - 1]] +
                    (text.charAt(sa[i]) == text.charAt(sa[i - 1]) ? 0 : 1);
        }

        int[] newSa = new int[n];
        int[] newClasses = new int[n];
        for (int h = 1; h < n && classes[sa[n - 1]] < n - 1; h *= 2) {
            for (int i = 0; i < n; i++) {
                newSa[i] = sa[i] - h;
                if (newSa[i] < 0) newSa[i] += n;
            }
            // counting sort by classes
            int[] count = new int[n];
            for (int c : classes) count[c]++;
            int[] pos = new int[n];
            pos[0] = 0;
            for (int i = 1; i < n; i++) pos[i] = pos[i - 1] + count[i - 1];
            int[] sorted = new int[n];
            for (int idx : newSa) {
                int c = classes[idx];
                sorted[pos[c]++] = idx;
            }
            System.arraycopy(sorted, 0, sa, 0, n);

            newClasses[sa[0]] = 0;
            for (int i = 1; i < n; i++) {
                int curr = sa[i], prev = sa[i - 1];
                int mid = (curr + h) % n, midPrev = (prev + h) % n;
                newClasses[curr] = newClasses[prev] +
                        ((classes[curr] != classes[prev] || classes[mid] != classes[midPrev]) ? 1 : 0);
            }
            System.arraycopy(newClasses, 0, classes, 0, n);
        }
        for (int i = 0; i < n; i++) rank[sa[i]] = i;
    }

    private void buildLCP() {
        int n = text.length();
        int k = 0;
        for (int i = 0; i < n; i++) {
            if (rank[i] == n - 1) {
                k = 0;
                continue;
            }
            int j = sa[rank[i] + 1];
            while (i + k < n && j + k < n && text.charAt(i + k) == text.charAt(j + k)) k++;
            lcp[rank[i]] = k;
            if (k > 0) k--;
        }
    }

    /** Find all starting positions of pattern (exact substring). */
    public List<Integer> search(String pattern) {
        List<Integer> hits = new ArrayList<>();
        if (pattern == null || pattern.isEmpty() || text.isEmpty()) return hits;
        int n = text.length();
        int lo = 0, hi = n;
        // lower bound
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            int cmp = compare(sa[mid], pattern);
            if (cmp < 0) lo = mid + 1;
            else hi = mid;
        }
        int start = lo;
        lo = 0;
        hi = n;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            int cmp = compare(sa[mid], pattern);
            if (cmp <= 0) lo = mid + 1;
            else hi = mid;
        }
        for (int i = start; i < lo; i++) {
            hits.add(sa[i]);
        }
        Collections.sort(hits);
        return hits;
    }

    private int compare(int suffixStart, String pattern) {
        int m = pattern.length();
        for (int i = 0; i < m; i++) {
            if (suffixStart + i >= text.length()) return -1;
            char a = text.charAt(suffixStart + i);
            char b = pattern.charAt(i);
            if (a != b) return Character.compare(a, b);
        }
        return 0;
    }

    public int[] getSuffixArray() {
        return sa.clone();
    }

    public int[] getLcp() {
        return lcp.clone();
    }

    public String getText() {
        return text;
    }
}
