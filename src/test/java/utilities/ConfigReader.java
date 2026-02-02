package utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	private static Properties prop;
	
	public ConfigReader()
	{
		try {
			FileInputStream fis=new FileInputStream(PathConstants.configFilePath);
			prop=new Properties();
			
			// load properties file into properties object
			prop.load(fis);
			
		} catch (FileNotFoundException e) {
			
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	 // get browser name
	
	public static String getBrowserName()
	{
		return prop.getProperty("browser");
	}
	
	 // Method to get application URL
    public static String getBaseUrl() {
        return prop.getProperty("baseUrl");
    }

    // Method to get username
    public static String getUsername() {
        return prop.getProperty("username");
    }

    // Method to get password
    public static String getPassword() {
        return prop.getProperty("password");
    }

    // Generic method to get any property value
    public static String getProperty(String key) {
        return prop.getProperty(key);
    }
}


