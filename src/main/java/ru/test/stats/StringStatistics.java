package ru.test.stats;

import ru.test.model.DataItem;
import ru.test.model.StringItem;

public class StringStatistics implements Statistics {
    private int count = 0;
    private int lengthMaxLine = 0;
    private int lengthMinLine = Integer.MAX_VALUE;

    @Override
    public void add(DataItem item) {
        StringItem stringItem = (StringItem) item;
        count++;
        lengthMinLine = Math.min(lengthMinLine, stringItem.getLength());
        lengthMaxLine = Math.max(lengthMaxLine, stringItem.getLength());
    }

    @Override
    public int getCount() {
        return count;
    }

    @Override
    public String getShortStats() {
        if (count == 0) return "Данных нет.";
        return String.valueOf(count);
    }

    @Override
    public String getFullStats() {
        if (count == 0) return "Данных нет.";
        return "Количество строковых элементов: " + count
                + "\nРазмер самой короткой строки: " + lengthMinLine
                + "\nРазмер самой длинной строки: " + lengthMaxLine
                + "\n---------------------------------------";
    }
}
