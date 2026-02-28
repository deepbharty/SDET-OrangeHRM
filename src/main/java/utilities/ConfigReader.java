package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public final class ConfigReader {

    private static Properties properties;


    private ConfigReader(){}


    private static void loadProperties() {

        if (properties == null) {
            properties = new Properties();
            try {
                FileInputStream fis = new FileInputStream(FrameworkConstants.CONFIG_PATH);
                properties.load(fis);
            } catch (IOException e) {
                throw new RuntimeException("Failed to load config.properties file", e);
            }
        }
    }

    public static String get(String key) {
        loadProperties();
        return properties.getProperty(key).trim();
    }
}
