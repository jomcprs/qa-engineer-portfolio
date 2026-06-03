package seleniumJava.functions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import seleniumJava.pages.SamplePage;
import seleniumJava.wrapperClasses.BaseClass;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Functions class - contains reusable actions using Page locators.
 * Demonstrates interaction with different web elements using List and HashMap.
 */
public class SampleFunctions extends BaseClass {

	// ==================== TEXT INPUT ====================

	public static void enterUsername(String username) {
		log("Entering username: %s", username);
		await(10).until(ExpectedConditions.visibilityOfElementLocated(SamplePage.USERNAME_INPUT));
		findElement(SamplePage.USERNAME_INPUT).clear();
		findElement(SamplePage.USERNAME_INPUT).sendKeys(username);
	}

	public static void enterPassword(String password) {
		log("Entering password");
		findElement(SamplePage.PASSWORD_INPUT).clear();
		findElement(SamplePage.PASSWORD_INPUT).sendKeys(password);
	}

	// ==================== BUTTON ====================

	public static void clickLogin() {
		log("Clicking Login button");
		await(10).until(ExpectedConditions.elementToBeClickable(SamplePage.LOGIN_BUTTON));
		findElement(SamplePage.LOGIN_BUTTON).click();
	}

	// ==================== DROPDOWN (SELECT) ====================

	public static void selectCountryByVisibleText(String country) {
		log("Selecting country: %s", country);
		Select dropdown = new Select(findElement(SamplePage.COUNTRY_DROPDOWN));
		dropdown.selectByVisibleText(country);
	}

	public static List<String> getAllDropdownOptions(By locator) {
		log("Getting all dropdown options");
		Select dropdown = new Select(findElement(locator));
		List<String> options = new ArrayList<>();
		for (WebElement option : dropdown.getOptions()) {
			options.add(option.getText());
		}
		return options;
	}

	// ==================== CHECKBOX ====================

	public static void setCheckbox(By locator, boolean check) {
		WebElement checkbox = findElement(locator);
		if (checkbox.isSelected() != check) {
			checkbox.click();
			log("Checkbox toggled to: %s", check);
		}
	}

	// ==================== RADIO BUTTON ====================

	public static void selectRadioButton(By locator) {
		log("Selecting radio button");
		findElement(locator).click();
	}

	// ==================== USING LIST - Collect Table Data ====================

	public static List<String> getTableColumnData(int columnIndex) {
		log("Collecting table column %d data into List", columnIndex);
		List<WebElement> rows = driver.findElements(SamplePage.TABLE_ROWS);
		List<String> columnData = new ArrayList<>();
		for (WebElement row : rows) {
			List<WebElement> cells = row.findElements(By.tagName("td"));
			if (cells.size() > columnIndex) {
				columnData.add(cells.get(columnIndex).getText());
			}
		}
		log("Collected %d values", columnData.size());
		return columnData;
	}

	// ==================== USING HASHMAP - Store Element States ====================

	public static Map<String, Boolean> getFormFieldStates() {
		log("Collecting form field enabled/disabled states into HashMap");
		Map<String, Boolean> fieldStates = new HashMap<>();
		fieldStates.put("username", findElement(SamplePage.USERNAME_INPUT).isEnabled());
		fieldStates.put("password", findElement(SamplePage.PASSWORD_INPUT).isEnabled());
		fieldStates.put("loginButton", findElement(SamplePage.LOGIN_BUTTON).isEnabled());
		fieldStates.put("rememberMe", findElement(SamplePage.REMEMBER_ME_CHECKBOX).isSelected());
		return fieldStates;
	}

	public static Map<String, String> getTableRowAsMap(int rowIndex) {
		log("Getting table row %d as HashMap (column name -> value)", rowIndex);
		Map<String, String> rowData = new HashMap<>();
		List<WebElement> headers = driver.findElements(By.xpath("//table[@id='dataTable']//th"));
		List<WebElement> cells = driver.findElements(
				By.xpath(String.format("//table[@id='dataTable']//tr[%d]/td", rowIndex)));
		for (int i = 0; i < headers.size() && i < cells.size(); i++) {
			rowData.put(headers.get(i).getText(), cells.get(i).getText());
		}
		return rowData;
	}

	// ==================== DYNAMIC ELEMENTS ====================

	public static void clickMenuByText(String menuText) {
		log("Clicking menu item: %s", menuText);
		By menuLocator = dynamicElement(SamplePage.MENU_ITEM, menuText);
		await(10).until(ExpectedConditions.elementToBeClickable(menuLocator));
		findElement(menuLocator).click();
	}

	public static String getTableCellValue(int row, int col) {
		By cellLocator = dynamicElement(SamplePage.TABLE_CELL, row, col);
		return findElement(cellLocator).getText();
	}

	// ==================== USING LIST - Validate Multiple Elements ====================

	public static List<String> getSearchResultTexts() {
		log("Collecting search results into List");
		List<WebElement> results = driver.findElements(SamplePage.SEARCH_RESULTS);
		List<String> texts = new ArrayList<>();
		for (WebElement result : results) {
			texts.add(result.getText());
		}
		return texts;
	}

	// ==================== USING HASHMAP - Multiple Dropdown Selections ====================

	public static void fillFormFromMap(Map<String, String> formData) {
		log("Filling form from HashMap with %d fields", formData.size());
		for (Map.Entry<String, String> entry : formData.entrySet()) {
			String field = entry.getKey();
			String value = entry.getValue();
			switch (field) {
				case "username": enterUsername(value); break;
				case "password": enterPassword(value); break;
				case "country": selectCountryByVisibleText(value); break;
				default: log("Unknown field: %s", field);
			}
		}
	}
}
