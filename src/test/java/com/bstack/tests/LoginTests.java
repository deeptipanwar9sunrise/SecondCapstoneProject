package com.bstack.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.bstack.base.BaseTest;
import com.bstack.pages.LoginPage;

public class LoginTests extends BaseTest {
	LoginPage lp;

	@Test(priority = 1)
	public void verifySignIn() {
		log.info("Login with valid credentials");
		lp = new LoginPage(driver);
		lp.getSignIn();
		lp.dologin("demouser", "testingisfun99");
		Assert.assertTrue(lp.isProductPageLoaded());
	}

	@Test(priority = 2)
	public void invalidCredential() {
		log.info("Login with invalid credentials");
		lp = new LoginPage(driver);
		lp.getSignIn();
		lp.dologin("image_not_loading_user", "testingisfun99");
		Assert.assertTrue(lp.isUserLoggedIn(), "Login was successful but product page didnt load properly");
	}
	

	@Test(priority = 3)
	public void emptyCredential() {
		log.info("Login with empty credentials");
		lp = new LoginPage(driver);
		lp.clickLoginWithoutCredentials();
		Assert.assertTrue(lp.isErrorDisplayed(),
	            "Error message not displayed for empty credentials");
	}
}