package Utils;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static volatile ConfigReader instance;
    private Properties props;

    //Constructor = automatic setup when object is created
    private ConfigReader() {
        props = new Properties();
        try {
           InputStream fis = getClass().getClassLoader().getResourceAsStream("config.properties");
            if(fis!= null){
                props.load(fis);
            }
            else{
                System.out.println("config.properties not found!");
            }
        }
        catch (Exception e) {
            throw new RuntimeException("Failed to load config file", e);
        }
    }

    //Created because we want only on shared configReader object for the whole framework this is the Singleton pattern
    public static ConfigReader getInstance() {
        if (instance == null) {
            // synchronized: This is called double-checked locking
            /* Because synchronized every time is slower.
            This locks only first creation ⚡
            After object exists → no lock needed. */
            synchronized (ConfigReader.class) {
                if (instance == null) {
                    instance = new ConfigReader();
                }
            }
        }
        return instance;
    }

    public String getProperty(String key) {
        return props.getProperty(key);
    }
}
