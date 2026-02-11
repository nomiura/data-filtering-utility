package ru.test.filter;

import ru.test.model.*;
import ru.test.stats.Statistics;

import java.io.*;
import java.math.*;
import java.util.*;

public class FileFilter {
    private final Map<DataType, Statistics> statisticsMap;

    public FileFilter(Map<DataType, Statistics> statisticsMap) {
        this.statisticsMap = statisticsMap;
    }

    public Map<DataType, List<DataItem>> processFiles(List<String> fileNames) {
        Map<DataType, List<DataItem>> map = new HashMap<>();

        for (DataType type : DataType.values()) {
            map.put(type, new ArrayList<>());
        }

        for (String fileName : fileNames) {
            try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    DataItem item = parseLine(line.trim());

                    if (item == null) continue;

                    DataType type = item.getDataType();
                    map.get(type).add(item);
                    updateStatistics(type, item);
                }
            } catch (FileNotFoundException e) {
                System.out.println("Файл не найден: " + fileName);
            } catch (IOException e) {
                System.out.println("Ошибка в чтении файла: " + fileName);
            }
        }
        return map;
    }

    public DataItem parseLine(String line) {
        if (line == null || line.trim().isEmpty()) return null;
        if (isInteger(line)) return new IntegerItem(new BigInteger(line));
        if (isFloat(line)) return new FloatItem(new BigDecimal(line));
        return new StringItem(line);
    }

    public boolean isInteger(String line) {
        try {
            new BigInteger(line);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isFloat(String line) {
        try {
            new BigDecimal(line);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private void updateStatistics(DataType type, DataItem item) {
        Statistics stats = statisticsMap.get(type);

        if (stats != null) {
            stats.add(item);
        }
    }
}
