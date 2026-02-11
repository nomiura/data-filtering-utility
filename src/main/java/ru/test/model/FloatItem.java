package ru.test.model;

import java.math.BigDecimal;

public class FloatItem extends DataItem {
    private final BigDecimal floatValue;

    public FloatItem(BigDecimal value) {
        super(String.valueOf(value));
        this.floatValue = value;
    }

    @Override
    public String getValue() {
        return String.valueOf(floatValue);
    }

    public BigDecimal getFloatValue() {
        return floatValue;
    }

    @Override
    public DataType getDataType() {
        return DataType.FLOAT;
    }

    @Override
    public String toString() {
        return floatValue.toString();
    }
}
