package com.bstack.tests;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.bstack.base.BaseTest;
import com.bstack.pages.CartPage;
import com.bstack.pages.LoginPage;
import com.bstack.pages.ProductPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AddtoCartTest extends BaseTest {
	public static final Logger log = LogManager.getLogger(AddtoCartTest.class);
	LoginPage lp;
	/*
	 * - TC_004: Add single item to cart - TC_005: Add multiple items to cart and
	 * verify cart count - TC_006: Remove item from cart
	 */

	@Test(priority = 1)
	public void addSingleProduct() {
		log.info("Add single product in cart");
		lp = new LoginPage(driver);
		lp.getSignIn();
		lp.dologin("demouser", "testingisfun99");
		ProductPage pp = new ProductPage(driver);
		//pp.getProductDetails();
		CartPage cp = new CartPage(driver);
		cp.addProductByIndex(0);
		cp.openCart();
		String count1 = cp.getCountInsideCart();
		System.out.println(count1);
		Assert.assertEquals(count1, "1", "Product not added to cart!");
		cp.closeCart();

	}

	@Test(priority = 2)
	public void addMultipleProducts() {
		log.info("Add multiple products in cart");
		LoginPage lp = new LoginPage(driver);
		lp.getSignIn();
		lp.dologin("demouser", "testingisfun99");

		CartPage cp = new CartPage(driver);
		cp.addMultipleProducts(0, 2);
		//cp.openCart();
		String count2 = cp.getCountInsideCart();
		System.out.println(count2);
		Assert.assertEquals(count2, "2", "Multiple products not added correctly!");
		cp.closeCart();
	}

	@Test(priority = 3)
	public void removeProductFromCart() {
		log.info("Remove product from cart");
		LoginPage lp = new LoginPage(driver);
		lp.getSignIn();
		lp.dologin("demouser", "testingisfun99");

		CartPage cp = new CartPage(driver);
		cp.addProductByIndex(0);
		cp.openCart();
		cp.removeItemFromCart();
		String count3 = cp.getCountInsideCart();
		System.out.println(count3);
		Assert.assertFalse(count3.equals("1"), "Product was not removed from cart!");
		cp.checkout();
		cp.closeCart();
	}

	@Test(priority = 4)
	public void verifyCheckoutWithoutItems() {
		log.info("Perform checkout without adding items");
		lp = new LoginPage(driver);
		lp.getSignIn();
		lp.dologin("demouser", "testingisfun99");
		ProductPage pp = new ProductPage(driver);
		pp.getProductDetails();
		CartPage cp = new CartPage(driver);
		cp.openCart();
		String count4 = cp.getCountInsideCart();
		System.out.println(count4);
		Assert.assertEquals(count4, "0", "Cart should be empty before checkout");
		cp.closeCart();
	}
}
