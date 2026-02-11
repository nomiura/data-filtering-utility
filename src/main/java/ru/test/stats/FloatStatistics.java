package ru.test.stats;

import ru.test.model.DataItem;
import ru.test.model.FloatItem;

import java.math.BigDecimal;

public class FloatStatistics implements Statistics {
    private int count = 0;
    private BigDecimal max = null;
    private BigDecimal min = null;
    private BigDecimal sum = BigDecimal.ZERO;

    @Override
    public void add(DataItem item) {
        FloatItem floatItem = (FloatItem) item;
        BigDecimal value = floatItem.getFloatValue();

        if (min == null) {
            min = value;
            max = value;
        } else {
            min = value.min(min);
            max = value.max(max);
        }
        sum = sum.add(value);
        count++;
    }

    public int getCount() {
        return count;
    }

    public BigDecimal getMax() {
        return max;
    }

    public BigDecimal getMin() {
        return min;
    }

    public BigDecimal getSum() {
        return sum.setScale(2, BigDecimal.ROUND_HALF_UP);
    }

    public BigDecimal getAverage() {
        if (count == 0) {
            return BigDecimal.ZERO;
        }

        return sum.divide(new BigDecimal(count), 2, BigDecimal.ROUND_HALF_UP);
    }


    @Override
    public String getShortStats() {
        if (count == 0) return "Данных нет.";
        return String.valueOf(getCount());
    }

    @Override
    public String getFullStats() {
        if (count == 0) return "Данных нет.";
        return "Количество целочисленных элементов: " + getShortStats()
                + "\nМинимальное значение: " + getMin()
                + "\nМаксимальное значение: " + getMax()
                + "\nСумма всех элементов: " + getSum()
                + "\nСреднее значение: " + getAverage()
                + "\n---------------------------------------";
    }
}
