package org.example;

import java.util.ArrayList;
import java.util.List;

public class TodoList {
    private final List<String> items = new ArrayList<>();
    private final List<Boolean> completed = new ArrayList<>();

    public void add(String item) {
        if (item != null) {
            item = item.trim();
            if (!item.isEmpty()) {
                items.add(item);
                completed.add(false);
            }
        }
    }

    public boolean remove(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
            completed.remove(index);
            return true;
        }
        return false;
    }

    public boolean done(int index) {
        if (index >= 0 && index < items.size()) {
            completed.set(index, true);
            return true;
        }
        return false;
    }

    public void clear() {
        items.clear();
        completed.clear();
    }

    public List<String> search(String query) {
        List<String> result = new ArrayList<>();

        if (query != null) {
            for (String item : items) {
                if (item.toLowerCase().contains(query.toLowerCase())) {
                    result.add(item);
                }
            }
        }

        return result;
    }

    public List<String> getAll() {
        List<String> result = new ArrayList<>();

        for (int i = 0; i < items.size(); i++) {
            if (completed.get(i)) {
                result.add("[x] " + items.get(i));
            } else {
                result.add(items.get(i));
            }
        }

        return result;
    }

    public int size() {
        return items.size();
    }
}