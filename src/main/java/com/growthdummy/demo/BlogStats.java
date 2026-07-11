package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 5). */
public final class BlogStats {

    private BlogStats() {
    }

    public static int count(List<Blog> items) {
        return items == null ? 0 : items.size();
    }
}
