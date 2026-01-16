package practice.pom.repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webDriverutility.WebDriverUtility;
/**
 * @author ranga
 * Contains Login page elements &business lib like login()
 */

public class Loginpage extends WebDriverUtility{
	WebDriver driver;
	                                                 //Object initialization
	public void LoginPage(WebDriver driver)
	{
		this.driver=driver;
	PageFactory.initElements(driver, this);
	}
                                                //Rule1:create a separte java class
	                                             //Rule2:Object Creation
@FindBy(name="user_name")
private WebElement usernameEdt;

@FindBy(name="user_password")
private WebElement passwordEdt;

@FindBy(name="submitButton")
private WebElement loginBtn;
//Rule3:Object Initization


//utilization
public WebElement getUsernameEdt() {
return usernameEdt;
}
public WebElement getPasswordEdt() {
return passwordEdt;
}
public WebElement getLoginBtn() {
return loginBtn;
}
/**
 * Login to application based username,password,url arguments
 * @param USERNAME
 * @param PASSWORD
 */
                                                                                 //Business Login
public void loginToApp(String USERNAME, String PASSWORD)
{
usernameEdt.sendKeys(USERNAME);
passwordEdt.sendKeys(PASSWORD);
loginBtn.click();
}
public void loginToapp(String uRL, String uSERNAME, String pASSWORD) {
	// TODO Auto-generated method stub
	
}
}
