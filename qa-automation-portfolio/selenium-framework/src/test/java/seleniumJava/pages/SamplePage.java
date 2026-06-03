package seleniumJava.pages;

import org.openqa.selenium.By;

/**
 * Page Object class - stores locators for web elements.
 * Follows modified POM pattern: pages hold locators, functions hold actions.
 */
public class SamplePage {

	// Text Input
	public static final By USERNAME_INPUT = By.id("username");
	public static final By PASSWORD_INPUT = By.id("password");

	// Buttons
	public static final By LOGIN_BUTTON = By.xpath("//button[@type='submit']");
	public static final By LOGOUT_BUTTON = By.cssSelector("a.logout");

	// Dropdown
	public static final By COUNTRY_DROPDOWN = By.id("country");

	// Checkbox
	public static final By REMEMBER_ME_CHECKBOX = By.id("rememberMe");

	// Radio Button
	public static final By GENDER_MALE_RADIO = By.xpath("//input[@value='male']");
	public static final By GENDER_FEMALE_RADIO = By.xpath("//input[@value='female']");

	// Links
	public static final By FORGOT_PASSWORD_LINK = By.linkText("Forgot Password?");

	// Dynamic Elements (use with BaseClass.dynamicElement)
	public static final By MENU_ITEM = By.xpath("//a[text()='%s']");
	public static final By TABLE_CELL = By.xpath("//table//tr[%s]/td[%s]");

	// Lists / Tables
	public static final By TABLE_ROWS = By.xpath("//table[@id='dataTable']//tr");
	public static final By SEARCH_RESULTS = By.cssSelector(".search-result-item");

	// Alert / Modal
	public static final By SUCCESS_MESSAGE = By.cssSelector(".alert-success");
	public static final By ERROR_MESSAGE = By.cssSelector(".alert-danger");
}
