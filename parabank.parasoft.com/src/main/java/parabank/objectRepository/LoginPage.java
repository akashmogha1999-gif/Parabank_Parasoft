package parabank.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	
	@FindBy(name="username")
	private WebElement username;
	
	@FindBy(name="password")
	private WebElement password;
	
	@FindBy(xpath="//input[@value='Log In']")
	private WebElement button;
	
	@FindBy(xpath="//p[@class='error']")
	private WebElement error;
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	private WebElement register;
	

	public LoginPage (WebDriver driver) {
		PageFactory.initElements(driver, this);
	}


	public WebElement getRegister() {
		return register;
	}

	public WebElement getUsername() {
		return username;
	}


	public WebElement getError() {
		return error;
	}


	public WebElement getPassword() {
		return password;
	}


	public WebElement getButton() {
		return button;
	}
	
	public void loginToApp(String USERNAME , String PASSWORD) {
		username.sendKeys(USERNAME);
		password.sendKeys(PASSWORD);
		button.click();
	}


	public void clickRegisterLink() {
		getRegister().click();
	}
}
