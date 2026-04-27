package testScript;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends Base{
	HomePage homepage;
	@Test(priority=1, groups= {"regression"}, retryAnalyzer = retry.Retry.class)
	public void verifyTheUserIsAbleToLoginUsingValidCredentials() throws IOException 
	{
		//String userNameValue="admin";
		//String passwordValue="admin";
		
		String userNameValue=ExcelUtility.getStringData(1, 0, "loginpage"); //retrieving username from the excel stored inside testData.xlsx 
		String passwordValue=ExcelUtility.getStringData(1, 1, "loginpage");
		
		LoginPage loginpage=new LoginPage(driver); 
		loginpage.enterUserName(userNameValue).enterPassword(passwordValue); //this can be called in the same line because it is 
		//loginpage.enterPassword(passwordValue);
		homepage=loginpage.clickOnSignInBtn();
		
		boolean homepage=loginpage.isHomePageDisplayed();
		Assert.assertTrue(homepage); //testcase will be failed when assert class returns false
	}
	@Test(priority=2)
	public void verifyTheUserIsUnableToLoginUsingWrongPassword() throws IOException 
	{
		//String userNameValue="admin";
		//String passwordValue="wrong";
		
		String userNameValue=ExcelUtility.getStringData(2, 0, "loginpage");
		String passwordValue=ExcelUtility.getStringData(2, 1, "loginpage");
		
		LoginPage loginpage=new LoginPage(driver); 
		loginpage.enterUserName(userNameValue);
		loginpage.enterPassword(passwordValue);
		loginpage.clickOnSignInBtn();
		
		boolean alertmsg=loginpage.isAlertMessageDisplayed();
		Assert.assertTrue(alertmsg);
	}
	@Test(priority=3)
	public void verifyTheUserIsUnableToLoginUsingWrongUserName() throws IOException 
	{
		//String userNamevalue="wrong";
		//String passwordvalue="admin";
		
		String userNamevalue=ExcelUtility.getStringData(3, 0, "loginpage");
		String passwordvalue=ExcelUtility.getStringData(3, 1, "loginpage");
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUserName(userNamevalue);
		loginpage.enterPassword(passwordvalue);
		loginpage.clickOnSignInBtn();
		
		boolean alertmsg=loginpage.isAlertMessageDisplayed();
		Assert.assertTrue(alertmsg);
	}
	@Test(priority=4)
	public void verifyTheUserIsUnableToLoginUsingInValidCredentials() throws IOException 
	{
		//String userNamevalue="wrong";
		//String passwordvalue="wrong";
		
		String userNamevalue=ExcelUtility.getStringData(4, 0, "loginpage");
		String passwordvalue=ExcelUtility.getStringData(4, 1, "loginpage");
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUserName(userNamevalue);
		loginpage.enterPassword(passwordvalue);
		loginpage.clickOnSignInBtn();
		
		boolean alertmsg=loginpage.isAlertMessageDisplayed();
		Assert.assertTrue(alertmsg);
	}
}
