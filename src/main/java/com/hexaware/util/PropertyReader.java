
package com.hexaware.util;

import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyReader {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = PropertyReader.class
                .getResourceAsStream("/db.properties")) {

            if (input == null) {
                throw new RuntimeException("db.properties file not found");
            }

            properties.load(input);

        } catch (IOException e) {
            throw new RuntimeException("Unable to load database properties", e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}
