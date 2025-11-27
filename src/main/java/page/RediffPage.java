package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class RediffPage 
{
	WebDriver driver;
	
	@FindBy(xpath="//input[@placeholder='Enter your full name']") WebElement FullName;
	@FindBy(xpath="//input[@placeholder='Enter Rediffmail ID']") WebElement email;
	@FindBy(id="newpasswd") WebElement pass;
	@FindBy(id="newpasswd1") WebElement pass1;
	@FindBy(xpath="//select[@class='day']") WebElement day;
	@FindBy(xpath="//select[@class='middle month']") WebElement mnth;
	@FindBy(xpath="//select[@class='year']") WebElement yr;

	
	
	//constructor
	public RediffPage (WebDriver driver)
	{
		 this.driver = driver;
		 PageFactory.initElements(driver, this);
	}
	
	public void name(String name)
	{
		FullName.sendKeys(name);
	}
	
	public void mail(String mail)
	{
		email.sendKeys(mail);
	}
	
	public void password(String password)
	{
		pass.sendKeys(password);
	}
	
	public void password1(String password1)
	{
		pass1.sendKeys(password1);
	}
	
	public void DobDay()
	{
		Select daydrop = new Select(day);
		daydrop.selectByValue("01");
	}
	
	public void DobMnth()
	{
		Select daydropmonth = new Select(mnth);
		daydropmonth.selectByVisibleText("APR");
	}

	public void DobYear()
	{
		Select daydropyear = new Select(yr);
		daydropyear.selectByIndex(7);
	}


}
