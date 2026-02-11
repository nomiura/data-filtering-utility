package ru.test.stats;

import ru.test.model.DataItem;

public interface Statistics {
    void add(DataItem item);

    String getShortStats();

    String getFullStats();

    int getCount();
}
