package testScript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class LoginClass extends Base{
	@Test
	public void correctUsernameCorrectPassword() {
		driver.navigate().to("https://groceryapp.uniqassosiates.com/admin/login");
		WebElement username=driver.findElement(By.xpath("//input[@placeholder='Username']"));
		username.sendKeys("admin");
		WebElement password=driver.findElement(By.xpath("//input[@placeholder='Password']"));
		password.sendKeys("admin");
		
		WebElement signInBtn=driver.findElement(By.xpath("//button[@type='submit']"));
		signInBtn.click();
		
		String currentURL=driver.getCurrentUrl();
		
		if (currentURL.contains("https://groceryapp.uniqassosiates.com/admin")) {
			System.out.println("Successfully logged In");
		}
	}
	@Test
	public void incorrectUsernameCorrectPassword() {
		driver.navigate().to("https://groceryapp.uniqassosiates.com/admin/login");
		WebElement username=driver.findElement(By.xpath("//input[@placeholder='Username']"));
		username.sendKeys("WrongUsername");
		WebElement password=driver.findElement(By.xpath("//input[@placeholder='Password']"));
		password.sendKeys("admin");
		
		WebElement signInBtn=driver.findElement(By.xpath("//button[@type='submit']"));
		signInBtn.click();
		
		WebElement alertbox=driver.findElement(By.xpath("//div[contains(@class,'alert-danger')]"));
		
	
		
		String alerttext=alertbox.getText();
		
		if (alerttext.contains("Invalid Username/Password")) {
			System.out.println("Login was not successful due to wrong username");
		}
		
	}
	@Test
	public void correctUsernameInCorrectPassword() {
		driver.navigate().to("https://groceryapp.uniqassosiates.com/admin/login");
		WebElement username=driver.findElement(By.xpath("//input[@placeholder='Username']"));
		username.sendKeys("admin");
		WebElement password=driver.findElement(By.xpath("//input[@placeholder='Password']"));
		password.sendKeys("wrongPassword");
		
		WebElement signInBtn=driver.findElement(By.xpath("//button[@type='submit']"));
		signInBtn.click();
		
		WebElement alertbox=driver.findElement(By.xpath("//div[contains(@class,'alert-danger')]"));
		
	
		
		String alerttext=alertbox.getText();
		
		if (alerttext.contains("Invalid Username/Password")) {
			System.out.println("Login was not successful due to wrong password");
		}
		
	}
	@Test
	public void incorrectUsernameInCorrectPassword() {
		driver.navigate().to("https://groceryapp.uniqassosiates.com/admin/login");
		WebElement username=driver.findElement(By.xpath("//input[@placeholder='Username']"));
		username.sendKeys("wrongUsername");
		WebElement password=driver.findElement(By.xpath("//input[@placeholder='Password']"));
		password.sendKeys("wrongPassword");
		
		WebElement signInBtn=driver.findElement(By.xpath("//button[@type='submit']"));
		signInBtn.click();
		
		WebElement alertbox=driver.findElement(By.xpath("//div[contains(@class,'alert-danger')]"));
		
	
		
		String alerttext=alertbox.getText();
		
		if (alerttext.contains("Invalid Username/Password")) {
			System.out.println("Login was not successful due to wrong username and password");
		}
		
	}
}
