package config;

import lombok.Getter;

import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

    @Getter
    private static final ConfigManager instance = new ConfigManager(); // eager initialization
    private final Properties prop; //final --> should not change once assigned
    private static final String CONFIG_FILE = "config.properties";

    private ConfigManager() {
        prop = new Properties();
        try(InputStream ip = getClass().getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            prop.load(ip);
        }catch (Exception e) {
            throw new IllegalStateException("Unable to load config.properties", e);
        }
    }

    public String getProperty(String key) {
        String value = prop.getProperty(key);
        if(value == null) {
            throw new RuntimeException("Value not found for: "+key);
        }
        return value;
    }
}

