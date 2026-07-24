package utility;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

	public static void main(String[] args) {
		System.out.println(ConfigReader.get("base.url"));

	}
	private static Properties prop;

    static {
        try {
            FileInputStream fis = new FileInputStream
            ("J:\\Eclipse Workspace\\APIProject\\src\\main\\java\\data.properties");
            prop = new Properties();
            prop.load(fis);
        } catch (Exception e) {
            throw new RuntimeException("Config not loaded");
        }
    }

    public static String get(String key) {
        return prop.getProperty(key);
    }

}
