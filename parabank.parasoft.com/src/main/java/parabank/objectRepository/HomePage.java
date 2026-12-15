package parabank.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	@FindBy(xpath="//a[normalize-space()='Accounts Overview']")
	private WebElement view;
	
	@FindBy(xpath="//p[contains(text(),'Your account was created successfully. You are now')]")
	private WebElement message;
	
	@FindBy(xpath="//a[normalize-space()='Open New Account']")
	private WebElement newacc;
	
	@FindBy(xpath="//a[normalize-space()='Log Out']")
	private WebElement logout;

	
	public WebElement getNewacc() {
		return newacc;
	}

	public WebElement getLogout() {
		return logout;
	}
	
	public WebElement getView() {
		return view;
	}

	public WebElement getMessage() {
		return message;
	}
	
	public HomePage (WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	
	public boolean verifyAccOverview() {
		return view.isDisplayed();
		

	}
}
