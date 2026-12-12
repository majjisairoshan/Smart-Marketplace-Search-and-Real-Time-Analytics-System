package com.smartweb.structure;

import java.util.*;

/**
 * Mo's algorithm for offline range-distinct queries.
 * Session 12 – offline query processing.
 */
public class MosAlgorithm {
    public static class Query {
        public final int id;
        public final int left;  // inclusive 0-based
        public final int right; // inclusive 0-based
        public int answer;

        public Query(int id, int left, int right) {
            this.id = id;
            this.left = left;
            this.right = right;
        }
    }

    private final int[] arr;
    private final int blockSize;
    private final int[] freq;
    private int distinct;

    public MosAlgorithm(int[] arr) {
        this.arr = arr;
        this.blockSize = (int) Math.sqrt(Math.max(1, arr.length)) + 1;
        int maxVal = 0;
        for (int v : arr) maxVal = Math.max(maxVal, v);
        this.freq = new int[maxVal + 1];
        this.distinct = 0;
    }

    public List<Query> process(List<Query> queries) {
        List<Query> sorted = new ArrayList<>(queries);
        sorted.sort((a, b) -> {
            int ba = a.left / blockSize;
            int bb = b.left / blockSize;
            if (ba != bb) return Integer.compare(ba, bb);
            return Integer.compare(a.right, b.right);
        });

        int curL = 0, curR = -1;
        distinct = 0;
        Arrays.fill(freq, 0);

        for (Query q : sorted) {
            while (curL > q.left) add(--curL);
            while (curR < q.right) add(++curR);
            while (curL < q.left) remove(curL++);
            while (curR > q.right) remove(curR--);
            q.answer = distinct;
        }
        // restore original order
        sorted.sort(Comparator.comparingInt(q -> q.id));
        return sorted;
    }

    private void add(int idx) {
        if (idx < 0 || idx >= arr.length) return;
        int v = arr[idx];
        if (v >= 0 && v < freq.length) {
            if (freq[v] == 0) distinct++;
            freq[v]++;
        }
    }

    private void remove(int idx) {
        if (idx < 0 || idx >= arr.length) return;
        int v = arr[idx];
        if (v >= 0 && v < freq.length) {
            freq[v]--;
            if (freq[v] == 0) distinct--;
        }
    }

    /** Naive reference for correctness checking. */
    public static int naiveDistinct(int[] arr, int left, int right) {
        Set<Integer> set = new HashSet<>();
        for (int i = left; i <= right && i < arr.length; i++) {
            set.add(arr[i]);
        }
        return set.size();
    }
}
