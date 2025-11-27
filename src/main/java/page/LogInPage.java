package page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogInPage 
{
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(id="email") WebElement email;
	@FindBy(name="pass") WebElement pass;
	@FindBy(xpath="//button[text()='Log in']") WebElement loginbtn;
	
	//constructor
	public LogInPage (WebDriver driver)
	{
		 this.driver = driver;
		 PageFactory.initElements(driver, this);
		 wait =  new WebDriverWait(driver, Duration.ofSeconds(20));
		 
	}
	
	public String title()
	{
		return driver.getTitle();
	}
	
	public void username(String username)
	{
		email.sendKeys(username);
	}
	
	public void passwrd(String passwrd)
	{
		pass.sendKeys(passwrd);
	}
	
	public void click()
	{
		wait.until(ExpectedConditions.elementToBeClickable(loginbtn));
		loginbtn.click();
	}

}
