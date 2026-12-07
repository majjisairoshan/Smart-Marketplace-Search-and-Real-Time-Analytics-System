package com.smartweb.structure;

/**
 * Lazy segment tree supporting range-add and range-sum queries.
 * Session 7 – lazy updates for inventory / sales adjustments.
 */
public class LazySegmentTree {
    private final long[] tree;
    private final long[] lazy;
    private final int n;

    public LazySegmentTree(int size) {
        this.n = size;
        this.tree = new long[4 * n];
        this.lazy = new long[4 * n];
    }

    public LazySegmentTree(long[] values) {
        this.n = values.length;
        this.tree = new long[4 * n];
        this.lazy = new long[4 * n];
        build(values, 1, 0, n - 1);
    }

    private void build(long[] values, int node, int start, int end) {
        if (start == end) {
            tree[node] = values[start];
            return;
        }
        int mid = (start + end) / 2;
        build(values, 2 * node, start, mid);
        build(values, 2 * node + 1, mid + 1, end);
        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }

    private void push(int node, int start, int end) {
        if (lazy[node] != 0) {
            tree[node] += lazy[node] * (end - start + 1);
            if (start != end) {
                lazy[2 * node] += lazy[node];
                lazy[2 * node + 1] += lazy[node];
            }
            lazy[node] = 0;
        }
    }

    public void rangeAdd(int left, int right, long delta) {
        rangeAdd(1, 0, n - 1, left, right, delta);
    }

    private void rangeAdd(int node, int start, int end, int left, int right, long delta) {
        push(node, start, end);
        if (start > right || end < left) return;
        if (start >= left && end <= right) {
            lazy[node] += delta;
            push(node, start, end);
            return;
        }
        int mid = (start + end) / 2;
        rangeAdd(2 * node, start, mid, left, right, delta);
        rangeAdd(2 * node + 1, mid + 1, end, left, right, delta);
        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }

    public long rangeSum(int left, int right) {
        return rangeSum(1, 0, n - 1, left, right);
    }

    private long rangeSum(int node, int start, int end, int left, int right) {
        if (start > right || end < left) return 0;
        push(node, start, end);
        if (start >= left && end <= right) return tree[node];
        int mid = (start + end) / 2;
        return rangeSum(2 * node, start, mid, left, right)
                + rangeSum(2 * node + 1, mid + 1, end, left, right);
    }

    public int size() {
        return n;
    }
}
