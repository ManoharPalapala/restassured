package config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

    private static final ConfigManager instance = new ConfigManager();
    private final Properties prop; //final --> should not change once assigned

    private ConfigManager() {
        prop = new Properties();
        try(InputStream ip = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            prop.load(ip);
        }catch (Exception e) {
            throw new RuntimeException("Config file not found");
        }
    }

    public static ConfigManager getInstance() {
        return instance;
    }

    public String getProp(String key) {
        String value = prop.getProperty(key);
        if(value == null) {
            throw new RuntimeException("Value not found for: "+key);
        }
        return value;
    }
}
