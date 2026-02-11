package ru.test;

import ru.test.cli.AppConfig;
import ru.test.cli.ArgsParser;
import ru.test.cli.StatsMode;
import ru.test.filter.FileFilter;
import ru.test.model.*;
import ru.test.stats.*;
import ru.test.writer.DataFileWriter;
import ru.test.writer.StatisticsPrinter;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArgsParser parser = new ArgsParser();
        AppConfig config = null;

        try {
            config = parser.parse(args);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            System.exit(1);
        }

        Map<DataType, Statistics> statsMap = new HashMap<>();

        statsMap.put(DataType.INTEGER, new IntegerStatistics());
        statsMap.put(DataType.FLOAT, new FloatStatistics());
        statsMap.put(DataType.STRING, new StringStatistics());

        FileFilter filter = new FileFilter(statsMap);

        Map<DataType, List<DataItem>> data = filter.processFiles(config.getInputFiles());

        DataFileWriter fileWriter = new DataFileWriter(config);
        fileWriter.write(data);

        if (config.getStatsMode() != StatsMode.NONE) {
            StatisticsPrinter statsPrinter = new StatisticsPrinter(config);
            statsPrinter.print(statsMap);
        }
    }
}
