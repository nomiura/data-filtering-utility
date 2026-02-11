package ru.test.cli;

import java.util.List;

public class AppConfig {
    private final boolean append;
    private final StatsMode statsMode;
    private final String outputFolder;
    private final String prefix;
    private final List<String> inputFiles;

    public AppConfig(boolean append, StatsMode statsMode, String outputFolder, String prefix, List<String> inputFiles) {
        this.append = append;
        this.statsMode = statsMode;
        this.outputFolder = outputFolder;
        this.prefix = prefix;
        this.inputFiles = inputFiles;
    }

    public boolean isAppend() {
        return append;
    }

    public StatsMode getStatsMode() {
        return statsMode;
    }

    public String getOutputFolder() {
        return outputFolder;
    }

    public String getPrefix() {
        return prefix;
    }

    public List<String> getInputFiles() {
        return inputFiles;
    }
}
