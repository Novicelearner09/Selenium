package test.create;

import java.time.Duration;

/**
 * Hello world!
 *
 */

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class App 
{
    public static void main( String[] args )
    {
    	ChromeDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/");

        driver.findElement(By.className("card-up")).click();

        driver.findElement(By.xpath("//span[@class='text' and text()='Text Box']")).click();

        driver.findElement(By.xpath("//input[@placeholder='Full Name']")).sendKeys("Shubham Choudhary");

        driver.findElement(By.xpath("//input[@placeholder='name@example.com']")).sendKeys("shuu@gmail.com");
        
        driver.findElement(By.id("currentAddress")).sendKeys("Vijay Nagar");

        driver.findElement(By.id("permanentAddress")).sendKeys("Dewas");

        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(By.id("submit")));

        // Remove any ads/iframes that might block the button
        ((JavascriptExecutor) driver).executeScript(
            "document.querySelectorAll('iframe, footer, div[id*=\"google_ads\"]').forEach(e => e.remove());"
        );

        // Scroll and click safely
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submit);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);

        // Verify output
        String output = driver.findElement(By.id("name")).getText();
        System.out.println("Output: " + output);


    }
}
