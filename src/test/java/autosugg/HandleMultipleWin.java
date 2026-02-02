package autosugg;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandleMultipleWin {
	
	
	@Test
	void multipleWinHandleTest()
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		// launch application
		driver.get("https://www.amazon.in/");
        String amazonWindow = driver.getWindowHandle();

        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.facebook.com/");
        String fbtitle=driver.getTitle();
        
        driver.switchTo().newWindow(WindowType.WINDOW);
        driver.get("https://www.facebook.com/");

/*
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.flipkart.in/");

        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.myntra.in/");
 */    
        Set<String> allwindows= driver.getWindowHandles();
        ArrayList<String> allwin=new ArrayList<>(allwindows);
        
        driver.switchTo().window(allwin.get(1));
        
        
    /*    for(String window : allwindows)
        {
        	driver.switchTo().window(window);
        	if(driver.getTitle().equals(fbtitle))
        	{
        		break;
        	}
        }
        System.out.println("Current page is facebook");
     */   
		
		
		
		
		
		
	}

}
