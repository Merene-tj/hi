package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import page.LogInPage;

public class LoginTest 
{
	WebDriver driver;
	
	@BeforeTest
	
	public void setUp()
	{
		 WebDriverManager.chromedriver().setup();
		 driver = new ChromeDriver();
		 driver.get("https://www.facebook.com/");
		 
	}
	
	@Test
	
	public void Login()
	{
		LogInPage obj = new LogInPage(driver);
		String titl = obj.title();
		Assert.assertEquals(titl, "Facebook – log in or sign up");
		obj.username("mere");
		obj.passwrd("hchiui78");
		obj.click();
	}

}
