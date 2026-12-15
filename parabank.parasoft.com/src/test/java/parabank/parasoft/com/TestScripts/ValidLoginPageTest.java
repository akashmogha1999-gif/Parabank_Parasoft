package parabank.parasoft.com.TestScripts;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import parabank.objectRepository.HomePage;
import parabank.objectRepository.LoginPage;
import parabank.parasoft.com.UTILITIES.ExcelUtility;
import parabank.parasoft.com.UTILITIES.FileUtility;

public class ValidLoginPageTest {

	public static void main(String[] args) throws IOException {
		
		FileUtility futil = new FileUtility();
		ExcelUtility eutil = new ExcelUtility();
		
		
		String BROWSER = futil.getDataFromPropertiesFile("browser");
		String URL = futil.getDataFromPropertiesFile("url");
		
		
		
		String USERNAME = eutil.getDataFromExcel("Login", 1, 0);
		String PASSWORD = eutil.getDataFromExcel("Login", 1, 1);
		String EXPECTED = eutil.getDataFromExcel("Login", 1, 2);
		
	
		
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
	
				
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.manage().window().maximize();
		
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(USERNAME, PASSWORD);
		
		HomePage hp = new HomePage(driver);
		String actualResult = hp.getView().getText();
		
		if(actualResult.contains("Accounts Overview") && EXPECTED.equalsIgnoreCase("pass")) {
			System.out.println("Login is Successful==PASS");
		}else {
			System.out.println("Login is UnSuccessful==FAIL");

		}
		
		driver.quit();
	
	
	}
	
	
		
		
	
	
	
}

