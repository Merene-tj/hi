package Facebook;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import FacebookPage.SignupPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import page.LogInPage;

public class FbTest 
{
WebDriver driver;
	
	@BeforeTest
	
	public void setUp()
	{
		 WebDriverManager.chromedriver().setup();
		 driver = new ChromeDriver();
		 driver.get("https://www.facebook.com/r.php?entry_point=login");
		 driver.manage().window().maximize();

		 
	}
	
	@Test (priority = 0)	
	public void SignUp()
	{
		SignupPage obj = new SignupPage(driver);
		obj.FirstName("merene");
		obj.LastName("T J");
		obj.DOBDay();
		obj.DOBMonth();
		obj.DOBYear();
		obj.Gender();
		obj.Email("mere@gmail.com");
		obj.Password("hchiui78");
		obj.SignUp();
	}

	
	@Test (priority = 1)	
	public void Login()
	{
		driver.navigate().to("https://www.facebook.com/");
		LogInPage obj = new LogInPage(driver);
		obj.username("mere");
		obj.passwrd("hchiui78");
		obj.click();
	}

}
