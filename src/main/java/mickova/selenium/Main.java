package mickova.selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        
        // Course content 64
        // Set up ChromeDriver
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        System.setProperty("webdriver.chrome.driver", "C:/Program Files/chromedriver-win64/chromedriver.exe/");
        WebDriver driver = new ChromeDriver(options);

        // Navigate to the webpage
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

        // Check if the return date is abled
        driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
        Assert.assertTrue(driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1"));
        Thread.sleep(2000);
        // Check if the return date is disabled
        driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).click();
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(By.id("Div1")).getDomAttribute("style").contains("0.5"));
        
        driver.quit();
    }
}