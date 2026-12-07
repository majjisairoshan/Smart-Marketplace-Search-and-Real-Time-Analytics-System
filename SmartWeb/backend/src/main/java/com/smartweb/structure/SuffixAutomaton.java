package com.smartweb.structure;

import java.util.*;

/**
 * Suffix automaton for fast substring membership.
 * Session 10 – suffix automata for description text.
 */
public class SuffixAutomaton {
    private static class State {
        Map<Character, Integer> next = new HashMap<>();
        int link = -1;
        int len;
        int firstPos = -1;
    }

    private final List<State> st = new ArrayList<>();
    private int last;

    public SuffixAutomaton() {
        st.add(new State()); // root
        last = 0;
    }

    public SuffixAutomaton(String text) {
        this();
        if (text != null) {
            for (char c : text.toCharArray()) {
                extend(c);
            }
        }
    }

    public void extend(char c) {
        int cur = st.size();
        st.add(new State());
        st.get(cur).len = st.get(last).len + 1;
        st.get(cur).firstPos = st.get(cur).len - 1;
        int p = last;
        while (p != -1 && !st.get(p).next.containsKey(c)) {
            st.get(p).next.put(c, cur);
            p = st.get(p).link;
        }
        if (p == -1) {
            st.get(cur).link = 0;
        } else {
            int q = st.get(p).next.get(c);
            if (st.get(p).len + 1 == st.get(q).len) {
                st.get(cur).link = q;
            } else {
                // clone
                int clone = st.size();
                State cloned = new State();
                cloned.next = new HashMap<>(st.get(q).next);
                cloned.link = st.get(q).link;
                cloned.len = st.get(p).len + 1;
                cloned.firstPos = st.get(q).firstPos;
                st.add(cloned);
                while (p != -1 && st.get(p).next.get(c) == q) {
                    st.get(p).next.put(c, clone);
                    p = st.get(p).link;
                }
                st.get(q).link = st.get(cur).link = clone;
            }
        }
        last = cur;
    }

    public boolean contains(String pattern) {
        if (pattern == null || pattern.isEmpty()) return true;
        int v = 0;
        for (char c : pattern.toCharArray()) {
            if (!st.get(v).next.containsKey(c)) return false;
            v = st.get(v).next.get(c);
        }
        return true;
    }

    public int stateCount() {
        return st.size();
    }

    public int transitionCount() {
        int t = 0;
        for (State s : st) t += s.next.size();
        return t;
    }
}
