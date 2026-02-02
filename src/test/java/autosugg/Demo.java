package autosugg;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo {

	WebDriver driver;

	@Test

	void test()
	{
		String timestamp= new SimpleDateFormat("dd-MM-yy_HH:mm:ss").format(new Date());
		System.out.println(timestamp+ "current time");
	}


}
