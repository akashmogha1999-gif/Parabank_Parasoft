package parabank.parasoft.com.TestScripts;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import parabank.objectRepository.LoginPage;
import parabank.parasoft.com.UTILITIES.ExcelUtility;
import parabank.parasoft.com.UTILITIES.FileUtility;

public class InvalidLoginPageTest {

   public static void main(String[] args) throws IOException {
		
		FileUtility futil = new FileUtility();
		ExcelUtility eutil = new ExcelUtility();
		
		
		String BROWSER = futil.getDataFromPropertiesFile("browser");
		String URL = futil.getDataFromPropertiesFile("url");
		
		
		String USERNAME = eutil.getDataFromExcel("Login", 2, 0);
		String PASSWORD = eutil.getDataFromExcel("Login", 2, 1);
		String EXPECTED = eutil.getDataFromExcel("Login", 2, 2);
		
		WebDriver driver = null;
		
		if(BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}
			if(BROWSER.equals("firefox")) {
				driver = new FirefoxDriver();
			}
				if(BROWSER.equals("edge")) {
					driver = new EdgeDriver();
				}
				  else {
					      driver = new ChromeDriver();
				}
	
				
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); //open app..
		driver.get(URL);
		driver.manage().window().maximize();
		
		LoginPage lp = new LoginPage(driver);                              //enter invalid credentials
		lp.loginToApp(USERNAME, PASSWORD);
		
		                                                                   //verify error msg
		String actualmsg = lp.getError().getText();
		
		if(actualmsg.contains("Error") && EXPECTED.equalsIgnoreCase("fail")) {
			
			System.out.println("InValid Login is Successful==PASS");
		}else {
			System.out.println("InValid Login is UnSuccessful==FAIL");

		}
		
		driver.quit();
	
	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
