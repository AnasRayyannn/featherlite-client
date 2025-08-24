package com.featherlite.client.util;

import java.util.ArrayDeque;
import java.util.Deque;

public class CpsCounter {
    private final Deque<Long> clicks = new ArrayDeque<>();

    public void click() {
        clicks.addLast(System.currentTimeMillis());
        prune();
    }

    public int getCps() {
        prune();
        return clicks.size();
    }

    private void prune() {
        long now = System.currentTimeMillis();
        while (!clicks.isEmpty() && now - clicks.peekFirst() > 1000) {
            clicks.removeFirst();
        }
    }
}