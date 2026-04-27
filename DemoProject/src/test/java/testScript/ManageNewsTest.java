package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;
import pages.ManageNewsPage;
import utilities.ExcelUtility;

public class ManageNewsTest extends Base{
	
	HomePage homepage;
	ManageNewsPage newspage;
	@Test(retryAnalyzer = retry.Retry.class)
	public void verifyManageNews() throws IOException {
		String userNameValue=ExcelUtility.getStringData(1, 0, "loginpage");
		String passwordValue=ExcelUtility.getStringData(1, 1, "loginpage");
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUserName(userNameValue).enterPassword(passwordValue);
		//loginpage.enterPassword(passwordValue);
		homepage=loginpage.clickOnSignInBtn();
		
		String newsText=ExcelUtility.getStringData(1, 0, "news");
		//ManageNewsPage managenews=new ManageNewsPage(driver);
		newspage=homepage.clickOnManageNewsMoreInfo();
		newspage.clickNewButton().enterNews(newsText);
		//managenews.enterNews(newsText);
		
		String alertText=newspage.verifyMessage();
		Assert.assertTrue(alertText.contains("News Created Successfully"));
		
	}
	
}
