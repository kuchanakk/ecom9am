package commonMethods;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestBase {

	protected static WebDriver driver;
	
	public void Browserinvoke(String browser) {
		
		
		if(browser.equals("Chrome")) {
			
			driver = new ChromeDriver();
			driver.get("https://www.advantageonlineshopping.com/#/");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			
			
		}else if(browser.equals("firefox")) {
			driver = new FirefoxDriver();
			driver.get("https://www.advantageonlineshopping.com/#/");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			
			
		}else if(browser.equals("edge")) {
			
			driver = new FirefoxDriver();
			driver.get("https://www.advantageonlineshopping.com/#/");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			
		}
		
		
	}
	
	
	
	
}
