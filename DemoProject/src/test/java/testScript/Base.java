package testScript;

import java.time.Duration;

import org.apache.commons.math3.geometry.spherical.twod.Edge;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import utilities.WaitUtility;

public class Base {
	public WebDriver driver;
	@Parameters("browser") //parameterization =>check if "browser" matches with parameter name (annotation that selenium provides to support crossbrowser testing
	@BeforeMethod(alwaysRun=true)
	public void browserInitialization(String browser) throws Exception {
		if(browser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}
		else {
			throw new Exception("Invalid Browser");
		}
		
		driver.get("https://groceryapp.uniqassosiates.com/admin/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(WaitUtility.IMPLICITWAIT));  //ofSeconds is a method in Duration class
		driver.manage().window().maximize();
		
	}
	@AfterMethod(alwaysRun=true)
	public void browserQuitAndClose() {
		driver.quit();
	}

}
