package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BlogService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Blog> items = new ArrayList<>();
    private long seq = 0;

    public List<Blog> findAll() {
        return items;
    }

    public Blog create(String name) {
        Blog item = new Blog(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Blog item) {
        System.out.println("created blog " + item.getId());
    }
}
