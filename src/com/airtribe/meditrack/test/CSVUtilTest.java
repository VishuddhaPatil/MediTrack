
package com.airtribe.meditrack.test;

import com.airtribe.meditrack.util.CSVUtil;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class CSVUtilTest {

    public static void main(String[] args) throws Exception {

        String filePath = "data/csv-util-test.csv";

        // Test 1: Convert values into a CSV row.
        String row = CSVUtil.toCsvRow(
                "1001",
                "Vishuddha Patil",
                "29",
                "B+",
                "No known allergies"
        );

        System.out.println("Generated CSV row:");
        System.out.println(row);

        // Test 2: Parse the CSV row.
        String[] values = CSVUtil.parseCsvRow(row);

        if (values.length != 5) {
            throw new AssertionError("CSV parsing failed.");
        }

        if (!values[1].equals("Vishuddha Patil")) {
            throw new AssertionError("Name parsing failed.");
        }

        // Test 3: Write records to a file.
        List<String> records = Arrays.asList(
                "1001,Vishuddha Patil,25,A+",
                "1002,Test Patient,30,O+"
        );

        CSVUtil.writeLines(filePath, records);

        // Test 4: Read records from the file.
        List<String> loadedRecords = CSVUtil.readLines(filePath);

        if (loadedRecords.size() != 2) {
            throw new AssertionError("CSV file reading failed.");
        }

        if (!loadedRecords.equals(records)) {
            throw new AssertionError("CSV records do not match.");
        }

        // Test 5: Preserve empty trailing values.
        String[] emptyValues =
                CSVUtil.parseCsvRow("1003,Test Patient,");

        if (emptyValues.length != 3 ||
                !emptyValues[2].isEmpty()) {
            throw new AssertionError(
                    "Empty CSV values were not preserved."
            );
        }

        System.out.println("\nAll CSVUtil tests passed!");

        // Clean up the test file.
        Files.deleteIfExists(Path.of(filePath));
    }
}
