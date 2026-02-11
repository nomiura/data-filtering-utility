package ru.test.model;

public class StringItem extends DataItem {
    private final String stringValue;

    public StringItem(String value) {
        super(value);
        this.stringValue = value;
    }

    @Override
    public String getValue() {
        return stringValue;
    }

    @Override
    public DataType getDataType() {
        return DataType.STRING;
    }

    @Override
    public String toString() {
        return stringValue;
    }

    public int getLength() {
        return stringValue.length();
    }
}