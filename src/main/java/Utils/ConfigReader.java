
package Utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    Properties prop = new Properties();
    InputStream input;

    public ConfigReader() {

        try {

            input = getClass().getClassLoader()
                    .getResourceAsStream("config.properties");

            if (input == null) {
                throw new RuntimeException(
                    "config.properties file not found"
                );
            }

            prop.load(input);

        } catch (IOException e) {

            e.printStackTrace();

        } finally {

            if (input != null) {
                try {
                    input.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public String getProperty(String key) {

        return prop.getProperty(key);
    }
}
