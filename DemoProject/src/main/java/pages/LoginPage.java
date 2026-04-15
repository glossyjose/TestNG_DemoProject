package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindBy(xpath="//input[@placeholder='Username']")WebElement username; //Usage of design pattern
	@FindBy(xpath="//input[@placeholder='Password']")WebElement password;
	@FindBy(xpath="//button[@type='submit']")WebElement signinbtn;
	
	public WebDriver driver;
	
	public LoginPage(WebDriver driver) //parameterized constructor
	{
		this.driver=driver;
		PageFactory.initElements(driver, this); //there are 2 parameters for initElements method =>used for initializing webElements ?? Can we use this method only inside constructor
	}
	public void enterUserName(String userNameValue) 
	{ 
		username.sendKeys(userNameValue);
	} 
	public void enterPassword(String passwordValue)
	{
		password.sendKeys(passwordValue);
	}
	
	public void clickOnSignInBtn() 
	{
		signinbtn.click();
	}
	

}
