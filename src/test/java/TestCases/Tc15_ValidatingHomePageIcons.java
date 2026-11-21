package TestCases;

import org.testng.annotations.Test;

import PageObjects.HomePage;
import testBase.BaseClass;

public class Tc15_ValidatingHomePageIcons  extends BaseClass{
@Test
	public void validateIcons()
	{
	
		HomePage hp=new HomePage(driver);
		hp.ValidateHomeIcon();
		hp.ValidateAboutIcon();
		hp.ValidateAboutIcon();
		
	}
}
