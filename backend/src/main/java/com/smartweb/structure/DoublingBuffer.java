package com.smartweb.structure;

import java.util.ArrayList;
import java.util.List;

/**
 * Doubling buffer with amortised analysis instrumentation.
 * Session 3 – amortised analysis of growing event storage.
 */
public class DoublingBuffer<T> {
    private Object[] data;
    private int size;
    private int capacity;
    private long totalCopies;
    private final List<String> growthLog = new ArrayList<>();

    public DoublingBuffer() {
        this.capacity = 1;
        this.data = new Object[1];
        this.size = 0;
        this.totalCopies = 0;
    }

    public DoublingBuffer(int initialCapacity) {
        this.capacity = Math.max(1, initialCapacity);
        this.data = new Object[this.capacity];
        this.size = 0;
        this.totalCopies = 0;
    }

    @SuppressWarnings("unchecked")
    public void append(T item) {
        if (size == capacity) {
            int oldCap = capacity;
            capacity *= 2;
            Object[] newData = new Object[capacity];
            System.arraycopy(data, 0, newData, 0, size);
            totalCopies += size;
            data = newData;
            growthLog.add(String.format("Resize %d -> %d (copied %d elements)", oldCap, capacity, size));
        }
        data[size++] = item;
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        return (T) data[index];
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return capacity;
    }

    public long getTotalCopies() {
        return totalCopies;
    }

    public List<String> getGrowthLog() {
        return new ArrayList<>(growthLog);
    }

    /**
     * Accounting method: each append pays 3 units – 1 for itself, 2 for future copy credit.
     * Potential method: Φ = 2*size - capacity (when size > capacity/2).
     */
    public double amortisedCostAccounting() {
        // Total real cost ≈ size + totalCopies; accounting shows O(1) amortised
        return size == 0 ? 0 : (double) (size + totalCopies) / size;
    }

    public List<T> toList() {
        List<T> list = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            list.add(get(i));
        }
        return list;
    }
}
