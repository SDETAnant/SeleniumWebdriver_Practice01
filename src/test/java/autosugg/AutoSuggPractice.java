package autosugg;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AutoSuggPractice {
    @Test
   
    public void launchBrowser()
    {
    	WebDriverManager.chromedriver().setup();
    	WebDriver driver =new ChromeDriver();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	driver.get("https://www.amazon.in/");
    	driver.manage().window().maximize();
    	driver.close();
    }
}
