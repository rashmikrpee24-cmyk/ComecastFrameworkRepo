package practice.pom.repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	//initialization
		public void HomePage(WebDriver driver)
		{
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
	//Business Login
	public void loginToApp(String USERNAME, String PASSWORD)
	{
	usernameEdt.sendKeys(USERNAME);
	passwordEdt.sendKeys(PASSWORD);
	loginBtn.click();
	}
	public void logOut() {
		// TODO Auto-generated method stub
		
	}
	public Object getContactlnk() {
		// TODO Auto-generated method stub
		return null;
	}
	public Object getcreateNewOrgBtn() {
		// TODO Auto-generated method stub
		return null;
	}}



