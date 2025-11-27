package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import page.RediffPage;


public class RediffTest 
{
WebDriver driver;
	
	@BeforeTest
	
	public void setUp()
	{
		 WebDriverManager.chromedriver().setup();
		 driver = new ChromeDriver();
		 driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		 
	}
	
	@Test
	
	public void Login()
	{
		RediffPage obj = new RediffPage(driver);
		obj.name("merene");
		obj.mail("mere");
		obj.password("hchiui78");
		obj.password1("hchiui78");
		obj.DobDay();
		obj.DobMnth();
		obj.DobYear();
		
	}

}
