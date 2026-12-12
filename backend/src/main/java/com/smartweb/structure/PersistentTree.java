package com.smartweb.structure;

import java.util.*;

/**
 * Path-copying persistent binary tree for versioned catalogue snapshots.
 * Session 8 – persistent catalogue snapshots.
 */
public class PersistentTree {
    public static class Node {
        final int key;
        final long value;
        final Node left, right;
        final int version;

        Node(int key, long value, Node left, Node right, int version) {
            this.key = key;
            this.value = value;
            this.left = left;
            this.right = right;
            this.version = version;
        }
    }

    private final List<Node> roots = new ArrayList<>();
    private int nextVersion = 0;

    public PersistentTree() {
        roots.add(null); // version 0 empty
    }

    /** Create a new version by updating (or inserting) a key. Returns new version id. */
    public int update(int baseVersion, int key, long value) {
        Node baseRoot = (baseVersion >= 0 && baseVersion < roots.size()) ? roots.get(baseVersion) : null;
        Node newRoot = updateRec(baseRoot, key, value, nextVersion + 1);
        roots.add(newRoot);
        nextVersion++;
        return nextVersion;
    }

    private Node updateRec(Node node, int key, long value, int ver) {
        if (node == null) {
            return new Node(key, value, null, null, ver);
        }
        if (key < node.key) {
            return new Node(node.key, node.value, updateRec(node.left, key, value, ver), node.right, ver);
        } else if (key > node.key) {
            return new Node(node.key, node.value, node.left, updateRec(node.right, key, value, ver), ver);
        } else {
            return new Node(key, value, node.left, node.right, ver);
        }
    }

    public Long query(int version, int key) {
        Node node = (version >= 0 && version < roots.size()) ? roots.get(version) : null;
        while (node != null) {
            if (key < node.key) node = node.left;
            else if (key > node.key) node = node.right;
            else return node.value;
        }
        return null;
    }

    public long sumAll(int version) {
        Node root = (version >= 0 && version < roots.size()) ? roots.get(version) : null;
        return sumRec(root);
    }

    private long sumRec(Node node) {
        if (node == null) return 0;
        return node.value + sumRec(node.left) + sumRec(node.right);
    }

    public int currentVersion() {
        return nextVersion;
    }

    public int versionCount() {
        return roots.size();
    }

    /** Approximate node count (shared structure makes exact hard without memo). */
    public int approximateNodes(int version) {
        Set<Node> seen = Collections.newSetFromMap(new IdentityHashMap<>());
        countNodes(roots.get(Math.min(version, roots.size() - 1)), seen);
        return seen.size();
    }

    private void countNodes(Node n, Set<Node> seen) {
        if (n == null || seen.contains(n)) return;
        seen.add(n);
        countNodes(n.left, seen);
        countNodes(n.right, seen);
    }
}
