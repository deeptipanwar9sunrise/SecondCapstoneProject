package com.bstack.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.bstack.base.BaseTest;
import com.bstack.pages.LoginPage;
import com.bstack.pages.ProductPage;

public class ProductTests extends BaseTest {
	@Test
	public void verifyProductCount() {
		log.info("Verify number of products in cart");
		LoginPage lp = new LoginPage(driver);
		lp.getSignIn();
		lp.dologin("demouser", "testingisfun99");
		Assert.assertTrue(lp.isProductPageLoaded());

		ProductPage pp = new ProductPage(driver);
		int count = pp.getCount();
		System.out.println("Total products: " + count);
		Assert.assertTrue(count > 0, "No products displayed!");
		pp.getProductDetails();
	
		}

}
