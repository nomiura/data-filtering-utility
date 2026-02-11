package ru.test.model;

import java.math.BigInteger;

public class IntegerItem extends DataItem {
    private final BigInteger intValue;

    public IntegerItem(BigInteger value) {
        super(String.valueOf(value));
        this.intValue = value;
    }

    @Override
    public String getValue() {
        return String.valueOf(intValue);
    }

    public BigInteger getIntValue() {
        return intValue;
    }

    @Override
    public DataType getDataType() {
        return DataType.INTEGER;
    }

    @Override
    public String toString() {
        return intValue.toString();
    }
}

