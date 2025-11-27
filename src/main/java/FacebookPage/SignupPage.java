package FacebookPage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignupPage 
{
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(name="firstname") WebElement frstname;
	@FindBy(name="lastname") WebElement lastname;
	@FindBy(name="birthday_day") WebElement day;
	@FindBy(name="birthday_month") WebElement mnth;
	@FindBy(name="birthday_year") WebElement yr;	
	@FindBy(xpath="//input[@class='_8esa']") WebElement gendr;
	@FindBy(name="reg_email__") WebElement mail;
	@FindBy(name="reg_passwd__") WebElement passwrd;
	@FindBy(name="websubmit") WebElement sgnup;
	
	//constructor
	public SignupPage (WebDriver driver)
	{
		 this.driver = driver;
		 PageFactory.initElements(driver, this);
		 wait =  new WebDriverWait(driver, Duration.ofSeconds(20));
		 
	}
	
	public void FirstName(String FirstName)
	{
		frstname.sendKeys(FirstName);
	}
	
	public void LastName(String LastName)
	{
		lastname.sendKeys(LastName);
	}
	
	public void DOBDay()
	{
		Select daydrop = new Select(day);
		daydrop.selectByValue("2");
	}

	
	public void DOBMonth()
	{
		Select daydropmonth = new Select(mnth);
		daydropmonth.selectByIndex(3);
	}
	
	public void DOBYear()
	{
		Select daydropyear = new Select(yr);
		daydropyear.selectByIndex(7);
	}
	
	public void Gender()
	{
		gendr.click();
	}

	public void Email(String Email)
	{
		mail.sendKeys(Email);
	}
	
	public void Password(String Password)
	{
		passwrd.sendKeys(Password);
	}
	
	public void SignUp()
	{
		wait.until(ExpectedConditions.elementToBeClickable(sgnup));
		sgnup.click();
	}

}
