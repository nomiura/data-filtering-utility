package ru.test.writer;

import ru.test.cli.AppConfig;
import ru.test.model.DataItem;
import ru.test.model.DataType;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class DataFileWriter {
    private AppConfig config;

    public DataFileWriter(AppConfig config) {
        this.config = config;
    }

    public void write(Map<DataType, List<DataItem>> data) {

        for (Map.Entry<DataType, List<DataItem>> entry : data.entrySet()) {

            if (entry.getValue().isEmpty()) continue;

            String fileName = createFileName(entry.getKey());
            writeToFile(fileName, entry.getValue());
        }
    }

    private String createFileName(DataType dataType) {
        String prefix = config.getPrefix() != null && !config.getPrefix().isEmpty() ? config.getPrefix() : "";
        String folder = config.getOutputFolder() != null && !config.getOutputFolder().isEmpty() ? config.getOutputFolder() : "";

        String fileName = prefix + dataType.name().toLowerCase() + "s.txt";

        if (folder.isEmpty()) return fileName;

        return Paths.get(folder, fileName).toString();
    }

    public void createADirectoryIfNotExists(String filePath) {
        Path path = Paths.get(filePath).getParent();
        if (path != null) {
            try {
                Files.createDirectories(path);
            } catch (IOException e) {
                throw new IllegalStateException("Не удалось создать директорию: " + path);
            }
        }
    }

    private void writeToFile(String fileName, List<DataItem> items) {
        createADirectoryIfNotExists(fileName);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, config.isAppend()))) {

            for (DataItem item : items) {
                writer.write(item.getValue());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Ошибка записи в файл: " + fileName);
        }
    }
}
