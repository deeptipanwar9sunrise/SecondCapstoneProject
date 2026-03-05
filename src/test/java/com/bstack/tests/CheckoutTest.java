package com.bstack.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.bstack.base.BaseTest;
import com.bstack.pages.CartPage;
import com.bstack.pages.CheckoutPage;
import com.bstack.pages.LoginPage;
import com.bstack.pages.ProductPage;

public class CheckoutTest extends BaseTest {
	/*-	TC_007: Place order with valid details 
	-	TC_008: Checkout flow without adding items (negative test) 
	*/

	LoginPage lp;

	@Test(priority = 1)
	public void checkoutDetails() {
		log.info("Enter the details on checkout page and perform Submit and ckick on Download reciept");
		lp = new LoginPage(driver);
		lp.getSignIn();
		lp.dologin("demouser", "testingisfun99");
		ProductPage pp = new ProductPage(driver);
		pp.getProductDetails();
		CartPage cp = new CartPage(driver);
		cp.addProductByIndex(1);
		String count = cp.getCountInsideCart();
		System.out.println(count);
		CheckoutPage checkoutcp = new CheckoutPage(driver);
		checkoutcp.checkout();
		checkoutcp.enterShippingDetails("Deepti", "Panwar", "Hiran Magri Sector 14", "Rajasthan", "313001");
		checkoutcp.continueCheckout();
		checkoutcp.placeOrderSummary();
		checkoutcp.isOrderSuccessful();
		checkoutcp.downloadRecipt();
		Assert.assertTrue(checkoutcp.isOrderSuccessful(), "Order placement failed!");
	}

	@Test(priority = 2)
	public void checkoutflowWithoutAddingItems() {
		log.info("Perform checkout without adding items");
		CartPage cp = new CartPage(driver);
		cp.openCart();

	}
}