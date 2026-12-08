
package com.airtribe.meditrack.util;

import com.airtribe.meditrack.exception.InvalidDataException;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public final class CSVUtil {

    private CSVUtil() {
        throw new UnsupportedOperationException(
                "CSVUtil is a utility class."
        );
    }


    // Write multiple lines to a CSV file
    public static void writeLines(
            String filePath,
            List<String> lines
    ) throws IOException {

        validateFilePath(filePath);

        if (lines == null) {
            throw new InvalidDataException(
                    "CSV lines cannot be null."
            );
        }

        Path path = Paths.get(filePath);

        // Create parent directories if they do not exist
        Path parent = path.getParent();

        if (parent != null) {
            Files.createDirectories(parent);
        }

        // try-with-resources automatically closes the writer
        try (BufferedWriter writer = Files.newBufferedWriter(
                path,
                StandardCharsets.UTF_8
        )) {

            for (String line : lines) {
                writer.write(line == null ? "" : line);
                writer.newLine();
            }
        }
    }

    // Read all lines from a CSV file
    public static List<String> readLines(
            String filePath
    ) throws IOException {

        validateFilePath(filePath);

        Path path = Paths.get(filePath);

        List<String> lines = new ArrayList<>();

        if (!Files.exists(path)) {
            return lines;
        }

        // try-with-resources automatically closes the reader
        try (BufferedReader reader = Files.newBufferedReader(
                path,
                StandardCharsets.UTF_8
        )) {

            String line;

            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }

        return lines;
    }

    // Convert values into a basic CSV row
    public static String toCsvRow(String... values) {

        if (values == null) {
            throw new InvalidDataException(
                    "CSV values cannot be null."
            );
        }

        StringBuilder row = new StringBuilder();

        for (int i = 0; i < values.length; i++) {

            if (i > 0) {
                row.append(",");
            }

            String value = values[i] == null ? "" : values[i];

            // Replace commas and line breaks for simple CSV storage
            value = value.replace(",", ";")
                    .replace("\n", " ")
                    .replace("\r", " ");

            row.append(value);
        }

        return row.toString();
    }

    // Parse a basic CSV row
    public static String[] parseCsvRow(String line) {

        if (line == null) {
            throw new InvalidDataException(
                    "CSV line cannot be null."
            );
        }

        return line.split(",", -1);
    }

    // Validate file path
    private static void validateFilePath(String filePath) {

        if (filePath == null || filePath.trim().isEmpty()) {
            throw new InvalidDataException(
                    "CSV file path cannot be empty."
            );
        }
    }
}
