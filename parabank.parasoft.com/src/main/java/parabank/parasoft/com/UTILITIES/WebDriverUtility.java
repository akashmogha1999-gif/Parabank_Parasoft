package parabank.parasoft.com.UTILITIES;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

	public WebDriver launchTheBrowser(String Browser) {
        
		WebDriver driver=null;
		
	    if(Browser.equals("chrome")) {
	    	driver=new ChromeDriver();
	    }else if(Browser.equals("firefox")){
	    	driver=new FirefoxDriver();
	    }else if(Browser.equals("edge")) {
	    	driver=new EdgeDriver();
	    }else {
	    	driver= new ChromeDriver();
	    }
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    return driver;
		
	   }
	
	
	    public void navigatetoUrl(WebDriver driver , String url) {
	    	driver.get(url);
	   }
	
	    public void closeBrowser(WebDriver driver) {
	    	driver.quit();
	    	
	    }
		public void clickTheElement(WebElement element) {
		element.click();
       }
		
		public void enterText(WebElement element , String text) {
			element.clear();
			element.sendKeys(text);
		}
		
		public String getText(WebElement element) {
			return element.getText();
			
		}
		
		public boolean isElementDisplayed(WebElement element) {
			return element.isDisplayed();
		}
		
		public void waitEleToBeVisible(WebDriver driver , WebElement element) {
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(element));
		}
		
		public Select dropdownObject(WebElement element) {
			Select sel = new Select(element);
			return sel;
		}
		
		
		public void handleDropdown(WebElement element , String text) {
			dropdownObject(element).selectByVisibleText(text);
		}
		
		
		public void handleDropdown1(WebElement element , String text) {
			dropdownObject(element).selectByIndex(0);
		}
		
		public void handleDropdown (String value,WebElement element) {
			Select sel = new Select(element);
			sel.selectByValue(value);
		}
		
		
}
