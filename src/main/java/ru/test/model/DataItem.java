package ru.test.model;

public abstract class DataItem {
    protected final String value;
    abstract public DataType getDataType();

    public DataItem(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Значение DataItem не может быть null");
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
