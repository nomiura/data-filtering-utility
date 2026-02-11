package ru.test.cli;

import java.util.ArrayList;
import java.util.List;

public class ArgsParser {

    public AppConfig parse(String[] args) {
        boolean append = false;
        StatsMode statsMode = StatsMode.NONE;
        String outputFolder = "";
        String prefix = "";
        List<String> inputFiles = new ArrayList<>();
        boolean shortStats = false;
        boolean fullStats = false;

        for (int i = 0; i < args.length; i++) {

            String arg = args[i];

            switch (arg) {
                case "-a" -> append = true;
                case "-s" -> {
                    statsMode = StatsMode.SHORT;
                    shortStats = true;
                }
                case "-f" -> {
                    statsMode = StatsMode.FULL;
                    fullStats = true;
                }
                case "-o" -> {
                    checkToValueExists(args, i);
                    outputFolder = args[i + 1];
                    i++;
                }
                case "-p" -> {
                    checkToValueExists(args, i);
                    prefix = args[i + 1];
                    i++;
                }
                default -> {
                    if (arg.startsWith("-")) {
                        throw new IllegalArgumentException("Ошибка: неизвестная опция: " + arg);
                    }
                    inputFiles.add(arg);
                }
            }
        }

        if (shortStats && fullStats) {
            throw new IllegalArgumentException("Ошибка: опции \"-s\" и \"-f\" взаимоисключающие. Проверьте корректность заданных опций при запуске.");
        }

        if (prefix.matches(".*[\\\\/:*?\"<>|].*")) {
            throw new IllegalArgumentException("Ошибка: недопустимые знаки в префиксе.");
        }

        if (inputFiles.isEmpty()) {
            throw new IllegalArgumentException("Ошибка: не указаны входные файлы для обработки.");
        }

        return new AppConfig(append, statsMode, outputFolder, prefix, inputFiles);
    }

    private void checkToValueExists(String[] args, int index) {
        if (index + 1 >= args.length || args[index + 1].startsWith("-")) {
            throw new IllegalArgumentException("Ошибка: проверьте корректность заданных опций при запуске.");
        }
    }
}
