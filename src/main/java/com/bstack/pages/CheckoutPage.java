package com.bstack.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
	private WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//div[text()='Checkout']")
	WebElement checkoutButton;

	@FindBy(xpath = "//input[@id='firstNameInput']")
	WebElement firstName;

	@FindBy(xpath = "//input[@id='lastNameInput']")
	WebElement lastName;

	@FindBy(xpath = "//input[@id='addressLine1Input']")
	WebElement address;

	@FindBy(xpath = "//input[@id='provinceInput']")
	WebElement state;

	@FindBy(xpath = "//input[@id='postCodeInput']")
	WebElement postalCode;

	@FindBy(xpath = "//button[@id='checkout-shipping-continue']")
	WebElement submitButton;

	@FindBy(xpath = "//section[@class ='cart-section optimizedCheckout-orderSummary-cartSection'][1]")
	WebElement checkoutOrderSummary;

	@FindBy(xpath = "//legend[normalize-space()='Your Order has been successfully placed.']")
	WebElement successOrderMessage;

	@FindBy(xpath = "//a[contains(text(),'Download order receipt')]")
	WebElement downloadRecipt;

//actions
	public void checkout() {
		checkoutButton.click();
	}

	public void enterShippingDetails(String fname, String lname, String addr, String st, String zip) {

		firstName.sendKeys(fname);
		lastName.sendKeys(lname);
		address.sendKeys(addr);
		state.sendKeys(st);
		postalCode.sendKeys(zip);
	}

	public void continueCheckout() {
		submitButton.click();
	}

	public void placeOrderSummary() {
		System.out.println(checkoutOrderSummary.getText());
	}

	public boolean isOrderSuccessful() {
		return successOrderMessage.isDisplayed();
	}

	public void downloadRecipt() {
		downloadRecipt.click();
	}
}
