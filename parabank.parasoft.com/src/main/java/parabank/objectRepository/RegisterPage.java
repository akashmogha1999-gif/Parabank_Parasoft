package parabank.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {

	@FindBy(id="customer.firstName")
	private WebElement firstname;
	
	@FindBy(id="customer.lastName")
	private WebElement lastname;
	
	@FindBy(id="customer.address.street")
	private WebElement address;
	
	@FindBy(id="customer.address.city")
	private WebElement city;
	
	@FindBy(id="customer.address.state")
	private WebElement state;
	
	@FindBy(id="customer.address.zipCode")
	private WebElement zipcode;
	
	@FindBy(id="customer.phoneNumber")
	private WebElement phone;
	
	@FindBy(id="customer.ssn")
	private WebElement ssn;
	
	@FindBy(id="customer.username")
	private WebElement username;
	
	@FindBy(id="customer.password")
	private WebElement password;
	
	@FindBy(id="repeatedPassword")
	private WebElement repeatpass;
	
	@FindBy(xpath="//input[@value='Register']")
	private WebElement button;
	
	@FindBy(id="repeatedPassword.errors")
	private WebElement confirmmsg;

	public WebElement getFirstname() {
		return firstname;
	}

	public WebElement getLastname() {
		return lastname;
	}

	public WebElement getAddress() {
		return address;
	}

	public WebElement getCity() {
		return city;
	}

	public WebElement getState() {
		return state;
	}

	public WebElement getZipcode() {
		return zipcode;
	}

	public WebElement getPhone() {
		return phone;
	}

	public WebElement getSsn() {
		return ssn;
	}

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getRepeatpass() {
		return repeatpass;
	}

	public WebElement getButton() {
		return button;
	}

	public WebElement getConfirmmsg() {
		return confirmmsg;
	}
	
	public RegisterPage (WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	
    public void registerToApp(String FIRSTNAME , String LASTNAME , String ADDRESS , String CITY ,String STATE , String ZIPCODE, String PHONE , String SSN , String USERNAME , String PASSWORD , String CONFIRMPASSWORD) {
    	
    	firstname.sendKeys(FIRSTNAME);
    	lastname.sendKeys(LASTNAME);
    	address.sendKeys(ADDRESS);
    	city.sendKeys(CITY);
    	state.sendKeys(STATE);
    	zipcode.sendKeys(ZIPCODE);
    	phone.sendKeys(PHONE);
    	ssn.sendKeys(SSN);
    	username.sendKeys(USERNAME);
    	password.sendKeys(PASSWORD);
    	confirmmsg.sendKeys(CONFIRMPASSWORD);
   
    	button.click();
    
    }
	
	
	
	
	
}
	
