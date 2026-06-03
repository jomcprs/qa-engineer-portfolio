package seleniumJava.wrapperClasses;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public abstract class BaseClass {

	private static final Logger logger = LogManager.getLogger(BaseClass.class);
	public static WebDriver driver;

	public static void setDriver(WebDriver webDriver) {
		driver = webDriver;
	}

	public static void log(String message) {
		logger.info(message);
	}

	public static void log(String message, Object... args) {
		logger.info(String.format(message, args));
	}

	public static WebElement findElement(By locator) {
		return driver.findElement(locator);
	}

	public static WebDriverWait await(int timeoutInSeconds) {
		return new WebDriverWait(driver, timeoutInSeconds);
	}

	public static void pause(int seconds) {
		try { Thread.sleep(seconds * 1000L); } catch (InterruptedException ignored) {}
	}

	public static By dynamicElement(By by, Object... values) {
		String xpath = by.toString().replace("By.xpath: ", "");
		return By.xpath(String.format(xpath, values));
	}

	private static final String SCREENSHOT_DIR = "target/screenshots";

	public static void screenshot(String message) {
		log("[SCREENSHOT] %s", message);
		try {
			Files.createDirectories(Paths.get(SCREENSHOT_DIR));
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
			String fileName = message.replaceAll("[^a-zA-Z0-9]", "_") + "_" + timestamp + ".png";
			File dest = new File(SCREENSHOT_DIR + "/" + fileName);
			Files.copy(src.toPath(), dest.toPath());
			log("[SCREENSHOT SAVED] %s", dest.getAbsolutePath());
		} catch (IOException e) {
			log("[SCREENSHOT FAILED] %s", e.getMessage());
		}
	}

	public static void awaitScreenshot(int timeout, By locator, String message) {
		await(timeout).until(ExpectedConditions.visibilityOfElementLocated(locator));
		screenshot(message);
	}

	public static void awaitScreenshot(int timeout, By locator, String message, Object... args) {
		await(timeout).until(ExpectedConditions.visibilityOfElementLocated(locator));
		screenshot(String.format(message, args));
	}
}
