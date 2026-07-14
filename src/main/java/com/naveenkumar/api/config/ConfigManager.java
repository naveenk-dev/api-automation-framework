package com.naveenkumar.api.config;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigManager
{
    private static final Properties properties = new Properties();

    private ConfigManager()
    {}

    static
    {
        loadProperties();
    }

    private static void loadProperties()
    {
        try (InputStream inputStream = ConfigManager.class.getClassLoader()
                .getResourceAsStream("config-qa.properties"))
        {
            if (inputStream == null)
            {
                throw new RuntimeException("Configuration file 'config-qa.properties' not found.");
            }
            properties.load(inputStream);
        }

        catch (IOException e)
        {
            throw new RuntimeException("Failed to load configuration file.", e);
        }
    }

    public static String getProperty(String key)
    {
        String value = properties.getProperty(key);
        if (value == null || value.trim().isEmpty())
        {
            throw new RuntimeException("Property '" + key + "' not found in config-qa.properties");
        }
        return value.trim();
    }
}
