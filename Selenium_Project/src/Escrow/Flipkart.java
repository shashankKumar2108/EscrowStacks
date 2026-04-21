package Escrow;

import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Flipkart {
public static void main(String[] args) throws Throwable {
	/* Sets path for chromedriver.exe*/
	System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
	/* Launches chrome browser(open web application) */
	WebDriver driver = new ChromeDriver();
	/* Defines an implicitly Wait for 30 sec*/
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    /* Maximizes the browser window */
    driver.manage().window().maximize();
    /* Retrieves the web app and waits until it's loaded */
    driver.get("https://www.flipkart.com/");
    
    /* Closes the Login pop up */
    driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
    
    /* Identifies the search box & enter the list */
    driver.findElement(By.xpath("(//input[@class='nw1UBF v1zwn25'])[1]")).sendKeys("Bluetooth Speakers");
    driver.findElement(By.xpath("//button[@type='submit']")).click();
    
    /* Identify and set Price — Low to High*/
    driver.findElement(By.xpath("//div[text()='Price -- Low to High']")).click();
    
    /* Identifies the Brand and clicks */
    driver.findElement(By.xpath("//div[text()='Brand']")).click();
    driver.findElement(By.xpath("//div[text()='boAt']")).click();
    
    /* Identifies the rating button */
    WebElement ratings = driver.findElement(By.xpath("//div[text()='Customer Ratings']"));
    Actions a = new Actions(driver);
    a.scrollToElement(ratings).perform();
    driver.findElement(By.xpath("//div[text()='4★ & above']")).click();
    
    /* Identifies the 1st product and clicks */
    String mainPage = driver.getWindowHandle();
    System.out.println("MainPageURL : " + driver.getCurrentUrl());
    WebElement product = driver.findElement(By.xpath("(//div[@class='RGLWAk'])[1]"));
    a.moveToElement(product).perform();
    driver.findElement(By.xpath("(//div[@class='RGLWAk'])[1]")).click();
    
    /* Switches the control to other "Tab" */
    Set<String> productPage = driver.getWindowHandles();
    for (String lv : productPage) {
		if (!lv.equals(mainPage)) {
			driver.switchTo().window(lv);
			break;
		}
	}
    
    /* Gets the current page URL */
    System.out.println("CurrentPageURL : " + driver.getCurrentUrl());
    System.out.println("-------------------------------------------------------------");
	    
    /* Identifies the offers and prints in console */
    List<WebElement> offers = driver.findElements(By.xpath("//div[@style='height: 84px; padding-top: 12px;']"));
    for (WebElement lv : offers) {
    System.out.println(lv.getText());
    System.out.println("-------------------------------------------------------------");
    }
	   
	/* Check availability and handle both scenarios */
	List<WebElement> addToCartBtn = driver.findElements(By.xpath("//div[text()='Add to cart']"));

	    if (addToCartBtn.size() > 0) {
	        // SCENARIO 1: Product is Available
	        addToCartBtn.get(0).click();
	        driver.findElement(By.xpath("//div[text()='Go to cart']")).click();
	        
	        Set<String> cartPage = driver.getWindowHandles();
	        for (String lv : cartPage) {
	            if (!lv.equals(mainPage)) {
	                driver.switchTo().window(lv);
	                break;
	            }
	        }
	        System.out.println("CartPageURL : " + driver.getCurrentUrl());
	        Thread.sleep(3000);
//	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        TakesScreenshot tdriver = (TakesScreenshot) driver;
	        File src = tdriver.getScreenshotAs(OutputType.FILE);
	        File dest = new File("./Escrow/cart_result.png");
	        FileUtils.copyFile(src, dest);

	    }
	    else {
	        // SCENARIO 2: Product is NOT Available
	        System.out.println("Product unavailable — could not be added to cart");
	        Thread.sleep(3000);
//	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        TakesScreenshot tdriver = (TakesScreenshot) driver;
	        File src = tdriver.getScreenshotAs(OutputType.FILE);
	        File dest = new File("./Escrow/result.png");
	        FileUtils.copyFile(src, dest);
	    }
	    
	    /* Closes the browser */
	    driver.quit();
}
}
