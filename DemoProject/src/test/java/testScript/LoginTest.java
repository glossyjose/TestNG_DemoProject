package testScript;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends Base{
	@Test
	public void verifyTheUserIsAbleToLoginUsingValidCredentials() throws IOException {
		//String userNameValue="admin";
		//String passwordValue="admin";
		
		String userNameValue=ExcelUtility.getStringData(1, 0, "loginpage"); //retrieving username from the excel stored inside testData.xlsx 
		String passwordValue=ExcelUtility.getStringData(1, 1, "loginpage");
		
		LoginPage loginpage=new LoginPage(driver); 
		loginpage.enterUserName(userNameValue);
		loginpage.enterPassword(passwordValue);
		loginpage.clickOnSignInBtn();
	}
	@Test
	public void verifyTheUserIsUnableToLoginUsingWrongPassword() throws IOException {
		//String userNameValue="admin";
		//String passwordValue="wrong";
		
		String userNameValue=ExcelUtility.getStringData(2, 0, "loginpage");
		String passwordValue=ExcelUtility.getStringData(2, 1, "loginpage");
		
		LoginPage loginpage=new LoginPage(driver); 
		loginpage.enterUserName(userNameValue);
		loginpage.enterPassword(passwordValue);
		loginpage.clickOnSignInBtn();
	}
	@Test
	public void verifyTheUserIsUnableToLoginUsingWrongUserName() throws IOException {
		//String userNamevalue="wrong";
		//String passwordvalue="admin";
		
		String userNamevalue=ExcelUtility.getStringData(3, 0, "loginpage");
		String passwordvalue=ExcelUtility.getStringData(3, 1, "loginpage");
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUserName(userNamevalue);
		loginpage.enterPassword(passwordvalue);
		loginpage.clickOnSignInBtn();
	}
	@Test
	public void verifyTheUserIsUnableToLoginUsingInValidCredentials() throws IOException {
		//String userNamevalue="wrong";
		//String passwordvalue="wrong";
		
		String userNamevalue=ExcelUtility.getStringData(4, 0, "loginpage");
		String passwordvalue=ExcelUtility.getStringData(4, 1, "loginpage");
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUserName(userNamevalue);
		loginpage.enterPassword(passwordvalue);
		loginpage.clickOnSignInBtn();
	}
}
