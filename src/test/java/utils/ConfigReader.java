package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigReader — Reads key-value pairs from config.properties.
 * Use ConfigReader.get("base.url") anywhere in your tests.
 */
public class ConfigReader {

    private static Properties properties;

    // Static block runs once when class is first loaded
    static {
        try {
            FileInputStream fis = new FileInputStream(
                "src/test/resources/config.properties");
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException(
                "ERROR: config.properties not found at src/test/resources/", e);
        }
    }

    public static String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("ERROR: Key '" + key + "' not found in config.properties");
        }
        return value.trim();
    }
}
