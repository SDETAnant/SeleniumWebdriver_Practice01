package utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ScreenshotUtil {
	@BeforeMethod
	public static String captureScreenshot(WebDriver driver, String screenshotName) throws IOException
	{
		// converting webdriver refernce to takesscreenshot interface
		TakesScreenshot ts=(TakesScreenshot) driver;
		//calling getscreenshotAs() to capturing the image and  storing it as a file
		File src=ts.getScreenshotAs(OutputType.FILE);
		//creaing a unique path to avaoid hard coding
		String timestamp=new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		System.out.println(timestamp);
		String path=System.getProperty("user.dir")+ "//screenshots//"+screenshotName+"_"+timestamp+".png";
		//creating a destination ath
		File dest=new File(path);

		FileUtils.copyFile(src, dest);
		return path;

	}

}
