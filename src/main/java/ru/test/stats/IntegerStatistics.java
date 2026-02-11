package ru.test.stats;

import ru.test.model.DataItem;
import ru.test.model.IntegerItem;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

public class IntegerStatistics implements Statistics {
    private int count = 0;
    private BigInteger max = null;
    private BigInteger min = null;
    private BigInteger sum = BigInteger.ZERO;

    @Override
    public void add(DataItem item) {
        IntegerItem integerItem = (IntegerItem) item;
        BigInteger value = integerItem.getIntValue();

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

    public BigInteger getMax() {
        return max;
    }

    public BigInteger getMin() {
        return min;
    }

    public BigInteger getSum() {
        return sum;
    }

    public BigDecimal getAverage() {
        if (count == 0) {
            return BigDecimal.ZERO;
        }

        return new BigDecimal(sum).divide(new BigDecimal(count), 2, RoundingMode.HALF_UP);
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
