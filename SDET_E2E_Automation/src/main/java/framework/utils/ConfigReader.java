package framework.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static final Properties properties = new Properties();

    public static void loadConfig() {
        String configFilePath = "src/main/resources/config.properties";
        try (FileInputStream fis = new FileInputStream(configFilePath)) {
            properties.load(fis);
            Loggers.info("Configuration file loaded successfully from: " + configFilePath);
        } catch (IOException e) {
            Loggers.error("Failed to load config.properties file from: " + configFilePath, e);
            throw new RuntimeException("Failed to load config.properties file", e);
        }
    }

    public static String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            Loggers.warn("Requested config key not found: " + key);
        } else {
            Loggers.debug("Config key retrieved: " + key + " = " + value);
        }
        return value;
    }
}
