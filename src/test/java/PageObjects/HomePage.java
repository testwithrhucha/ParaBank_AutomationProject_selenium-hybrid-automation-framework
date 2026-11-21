package PageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
		
	}

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	@FindBy(xpath = "//a[normalize-space()='home']")
	WebElement HomeIconLink;
	
	@FindBy(xpath = "//a[normalize-space()='about']")
	WebElement AboutIconLink;
	
	@FindBy(xpath = "//a[normalize-space()='contact']")
	WebElement ContactIconLink;
	
	public void ValidateHomeIcon()
	{
		HomeIconLink.click();
		String title=driver.getTitle();
		Assert.assertEquals(title, "ParaBank | Welcome | Online Banking");
	
	}
	
	public void ValidateAboutIcon()
	{
		AboutIconLink.click();
		String title=driver.getTitle();
		Assert.assertEquals(title, "ParaBank | About Us");
	
	}
	
	public void ValidateContactIcon()
	{
		ContactIconLink.click();
		String title=driver.getTitle();
		Assert.assertEquals(title, "ParaBank | Customer Care");
	
	}
}
