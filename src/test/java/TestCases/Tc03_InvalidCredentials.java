package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.LoginPage;
import testBase.BaseClass;

public class Tc03_InvalidCredentials extends BaseClass {

	@Test
	public void verify_account_login() {
		LoginPage lp = new LoginPage(driver);
		
		if (lp.isUser == true) {  // user is part of appn...
			
			
			//  old register data erlier 1 hrs  data > manually/hard coded register it ...
			
			// then database refreshed..   how to run vs code mdhe codex kas use krel ...
			
			
			lp.setUsername("rhucha");
			lp.setPassword("rhucha123");
			lp.loginbtnclick();
		}
		else {
			// user doesnot exist .... 
			// failed  ---invalid user and suggest to register ...
		}
		String confmsg = lp.getConfirmationMsg();

		Assert.assertEquals(confmsg, "The username and password could not be verified.");
	}

}
