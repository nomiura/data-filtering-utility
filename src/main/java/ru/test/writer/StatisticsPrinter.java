package ru.test.writer;

import ru.test.cli.AppConfig;
import ru.test.cli.StatsMode;
import ru.test.model.DataType;
import ru.test.stats.Statistics;

import java.util.Map;

public class StatisticsPrinter {
    private AppConfig config;

    public StatisticsPrinter(AppConfig config) {
        this.config = config;
    }

    public void print(Map<DataType, Statistics> statsMap) {
        if (statsMap == null || statsMap.isEmpty()) {
            System.out.println("Статистики для пустых файлов нет.");
            return;
        }

        System.out.println("---------------------------------------");
        System.out.println("Статистика(" + config.getStatsMode() + "):");
        System.out.println("---------------------------------------");

        for (Map.Entry<DataType, Statistics> entry : statsMap.entrySet()) {
            Statistics stats = entry.getValue();

            if (stats.getCount() == 0) continue;

            System.out.println(entry.getKey() + "S:\n"
                    + (config.getStatsMode() == StatsMode.FULL
                    ? stats.getFullStats()
                    : stats.getShortStats())
            );
        }
    }
}
