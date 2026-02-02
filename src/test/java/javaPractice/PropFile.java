package javaPractice;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropFile {
	
	// throws decalaring checked exception to caller
	
	public static Properties loadconfig(String filepath) throws FileNotFoundException, IOException 
	{
		if(filepath==null || filepath.isEmpty())
		{
			throw new IllegalArgumentException("config file path is empty or null");
		}
		FileInputStream fis=new FileInputStream(filepath);
		Properties prop = new Properties();
		prop.load(fis);
		return prop;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
