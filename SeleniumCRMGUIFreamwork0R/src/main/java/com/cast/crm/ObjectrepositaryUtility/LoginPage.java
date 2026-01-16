package com.cast.crm.ObjectrepositaryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.comcast.crm.generic.webDriverutility.WebDriverutility01;

	public class LoginPage extends WebDriverWait{//nameofclassshouldbenameofpagename
		//rule1 create a separate java class
		//rule2 object Creation using @Findby
		//createonemoredriverobjectglobal
		WebDriver driver;
		//asperrule3initialiaztaionshouldbedoneinconstructor
		public LoginPage(WebDriver driver){//loadingtheobject//driverpassedfromtestscript
			//everytestscriptlaunchesnewbrowser//driverisocatothisconstructor
		//executionofallfindbyannotationandloadelementwithcurrentaddress 
			this.driver=driver;//getdriverobjectinpomclasses
			PageFactory.initElements(driver, this);//thisforcurrentobjectreference//LoginPage.class
		}
		
		@FindBy(name="user_name")
		private WebElement usernameEdt;//storethelem

		@FindBy(name="user_password")
		private WebElement passwordEdt;
		
		@FindBy(id="submitButton")
		private WebElement loginBtn;
		     //Rule3 : Object Initialization
		
		//Rule4: Object Encapsulation
			//mouserightclick//source//generategetters
		public WebElement getUsernameEdt() {
			return usernameEdt;
		}

		public WebElement getPasswordEdt() {
			return passwordEdt;
		}

		public WebElement getLoginBtn() {
			return loginBtn;
		}
		//rule5 :provide Action//bybusinesslibrary//specifictobusiness
		//thismethodcannotbeusedforotherapplication
		public void loginToapp(String url,String username , String password) {
			//driverobjectinsidebusinessmethod
			waitPageToLoad(driver);
			driver.get(url);
			driver.manage().window().maximize();
			usernameEdt.sendKeys(username);
			passwordEdt.sendKeys(password);
			loginBtn.click();
		}

		private void waitPageToLoad(WebDriver driver2) {
			// TODO Auto-generated method stub
			
		}}

