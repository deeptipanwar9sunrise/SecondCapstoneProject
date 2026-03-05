package com.bstack.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.bstack.pages.LoginPage;
import com.bstack.pages.ProductPage;

public class CartPage {
	private WebDriver driver;

	public CartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

//locators

	@FindBy(xpath = "//div[@class='shelf-item__buy-btn']")
	List<WebElement> addToCartButtons;
	@FindBy(xpath = "//div[@class='shelf-item__details']")
	List<WebElement> productsinsidecart;
	@FindBy(xpath = "//span[@class='bag__quantity']")
	WebElement bagquantity;
	@FindBy(xpath = "//div[@class='shelf-item__del']")
	WebElement removeitem;
	@FindBy(css = ".buy-btn")
	WebElement checkoutButton;
	@FindBy(css = "span.bag")
	WebElement cartIcon;
	@FindBy(css = ".float-cart__close-btn")
	WebElement closeCartButton;

	public void addProductByIndex(int index) {
		addToCartButtons.get(index).click();
	}

	public void openCart() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		wait.until(ExpectedConditions.elementToBeClickable(cartIcon));
		cartIcon.click();
	}

	public void addMultipleProducts(int startIndex, int count) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		for (int i = startIndex; i < startIndex + count; i++) {
			wait.until(ExpectedConditions.elementToBeClickable(addToCartButtons.get(i))).click();
			wait.until(ExpectedConditions.visibilityOf(closeCartButton));

			closeCartButton.click();
		}
	}

	public void checkProductsInsideCart() {
		for (WebElement insideCart : productsinsidecart) {
			System.out.println(insideCart.getText());
		}
	}

	public String getCountInsideCart() {
		try {
			String count = bagquantity.getText();

			if (count.isEmpty()) {
				return "0";
			}

			return count;

		} catch (Exception e) {
			return "0";
		}
	}

	public void removeItemFromCart() {
		removeitem.click();
	}

	public void checkout() {
		checkoutButton.click();
	}

	public void closeCart() {

		try {
			if (closeCartButton.isDisplayed()) {
				closeCartButton.click();
			}
		} catch (Exception e) {
			System.out.println(e.getLocalizedMessage()); // cart already closed
		}
	}
}