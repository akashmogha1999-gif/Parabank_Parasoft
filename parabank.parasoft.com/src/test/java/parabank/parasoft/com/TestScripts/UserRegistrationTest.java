package parabank.parasoft.com.TestScripts;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import parabank.objectRepository.LoginPage;
import parabank.objectRepository.RegisterPage;
import parabank.parasoft.com.UTILITIES.ExcelUtility;
import parabank.parasoft.com.UTILITIES.FileUtility;
import parabank.parasoft.com.UTILITIES.JavaUtility;

public class UserRegistrationTest {

	public static void main(String[] args) throws IOException {
		
		FileUtility futil = new FileUtility();
		ExcelUtility eutil = new ExcelUtility();
		JavaUtility jutil = new JavaUtility();
		
		String BROWSER = futil.getDataFromPropertiesFile("browser");
		String URL = futil.getDataFromPropertiesFile("url");
		
		String FIRSTNAME = eutil.getDataFromExcel("Register", 1, 0);
		String LASTNAME = eutil.getDataFromExcel("Register", 1, 1);
		String ADDRESS = eutil.getDataFromExcel("Register", 1, 2);
		String CITY = eutil.getDataFromExcel("Register", 1, 3);
		String STATE = eutil.getDataFromExcel("Register", 1, 4);
		String ZIPCODE = eutil.getDataFromExcel("Register", 1, 5);
		String PHONE = eutil.getDataFromExcel("Register", 1, 6);
		String SSN = eutil.getDataFromExcel("Register", 1, 7);
		String PASSWORD = eutil.getDataFromExcel("Register", 1, 8) + jutil.generatePassword();
		String CONFIRMPASSWORD = eutil.getDataFromExcel("Register", 1, 9) + jutil.generatePassword();
		
		String USERNAME = FIRSTNAME + jutil.getRandomNumber();
		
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
		lp.clickRegisterLink();
		
		RegisterPage rp = new RegisterPage(driver);
		
		rp.registerToApp(FIRSTNAME,LASTNAME,ADDRESS,CITY,STATE,ZIPCODE,PHONE,SSN,USERNAME,PASSWORD,CONFIRMPASSWORD );
		 
		WebElement ActualMsg = rp.getConfirmmsg();
		
		if(ActualMsg.getText().contains("successfully")) {
			System.out.println(USERNAME + "Registration is Succesful==Pass");
		}else {
			System.out.println(USERNAME + "Registration is not Succesful==Fail");

			driver.quit();
		}
		
	}
}
