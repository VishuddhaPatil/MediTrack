
package com.airtribe.meditrack.util;

import com.airtribe.meditrack.exception.InvalidDataException;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class SerializationUtil {

    private SerializationUtil() {
        throw new UnsupportedOperationException(
                "SerializationUtil is a utility class."
        );
    }

    // Save a Java object to a file.
    public static void saveObject(String filePath, Object object)
            throws IOException {

        if (filePath == null || filePath.trim().isEmpty()) {
            throw new InvalidDataException(
                    "File path cannot be empty."
            );
        }

        if (!(object instanceof java.io.Serializable)) {
            throw new InvalidDataException(
                    "Object must implement Serializable."
            );
        }

        Path path = Paths.get(filePath);

        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(path.toFile()))) {

            output.writeObject(object);
        }
    }

    // Read a Java object from a file.
    public static Object loadObject(String filePath)
            throws IOException, ClassNotFoundException {

        if (filePath == null || filePath.trim().isEmpty()) {
            throw new InvalidDataException(
                    "File path cannot be empty."
            );
        }

        Path path = Paths.get(filePath);

        if (!Files.exists(path)) {
            throw new IOException(
                    "Serialization file does not exist: " + filePath
            );
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(path.toFile()))) {

            return input.readObject();
        }
    }
}
