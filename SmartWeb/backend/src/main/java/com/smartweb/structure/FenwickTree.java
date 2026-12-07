package com.smartweb.structure;

/**
 * Fenwick (Binary Indexed) Tree for point updates and prefix / range sums.
 * Session 7 – exact range analytics.
 */
public class FenwickTree {
    private final long[] bit;
    private final int n;

    public FenwickTree(int size) {
        this.n = size;
        this.bit = new long[n + 1];
    }

    public FenwickTree(long[] values) {
        this.n = values.length;
        this.bit = new long[n + 1];
        for (int i = 0; i < n; i++) {
            add(i + 1, values[i]);
        }
    }

    /** 1-based index point update */
    public void add(int index, long delta) {
        for (; index <= n; index += index & -index) {
            bit[index] += delta;
        }
    }

    /** Prefix sum [1..index] */
    public long prefixSum(int index) {
        long sum = 0;
        for (; index > 0; index -= index & -index) {
            sum += bit[index];
        }
        return sum;
    }

    /** Range sum [left..right] inclusive, 1-based */
    public long rangeSum(int left, int right) {
        if (left > right) return 0;
        return prefixSum(right) - prefixSum(left - 1);
    }

    public int size() {
        return n;
    }
}
