//package autosugg;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.Select;
//import org.testng.Assert;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.Test;
//import io.github.bonigarcia.wdm.WebDriverManager;
//import java.time.Duration;
//
///**
// * This class demonstrates how to handle Static Dropdowns using the Select class.
// * NOTE: The 'Select' class in Selenium only works with HTML <select> tags.
// * It cannot be used for the Auto-Suggestion input from the previous example.
// * * Target Site: rahulshettyacademy.com/dropdownsPractise/
// * Scenario: Select 'USD', 'AED', and 'INR' from the Currency dropdown.
// */
//public class AutoSugg01 {
//    WebDriver driver;
//    @BeforeMethod
//    public void setup() 
//    {
//    	WebDriverManager.chromedriver().setup();
//    	driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//    }
//    @Test
//    public void handleSelectDropdownTest() throws InterruptedException {
//        // 1. Navigate to the practice page
//        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
//        Thread.sleep(7000);
//        // 2. Locate the static dropdown element (Tag name must be <select>)
//        WebElement staticDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
//        // 3. Instantiate the Select class
//        Select dropdown = new Select(staticDropdown);
//        // --- Strategy A: Select by Index ---
//        // Selects the option at index 3 (usually the 4th item, index starts at 0)
//        dropdown.selectByIndex(3); 
//        String optionAtIndex3 = dropdown.getFirstSelectedOption().getText();
//        System.out.println("Selected by Index (3): " + optionAtIndex3);
//        Assert.assertEquals(optionAtIndex3, "USD");
//        Thread.sleep(5000);
//        // --- Strategy B: Select by Visible Text ---
//        // Selects the option that displays the text "AED"
//        dropdown.selectByVisibleText("AED");
//        String optionByText = dropdown.getFirstSelectedOption().getText();
//        System.out.println("Selected by Visible Text: " + optionByText);
//        Assert.assertEquals(optionByText, "AED");
//        Thread.sleep(5000);
//        // --- Strategy C: Select by Value Attribute ---
//        // Selects the option where value="INR" (e.g., <option value="INR">India Rupee</option>)
//        dropdown.selectByValue("INR");
//        String optionByValue = dropdown.getFirstSelectedOption().getText();
//        System.out.println("Selected by Value: " + optionByValue);
//        Assert.assertEquals(optionByValue, "INR");
//        Thread.sleep(5000);
//    }
//    @AfterMethod
//    public void tearDown() 
//     {
//        if (driver != null) 
//        {
//            driver.quit();
//        }
//    }
//}