package seleniumJava.scripts;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import seleniumJava.contexts.SampleContext;
import seleniumJava.functions.SampleFunctions;
import seleniumJava.preconditions.PRE_FetchSampleData;
import seleniumJava.wrapperClasses.BaseClass;

public class SAMPLE01_SmokeTest extends BaseClass {

	private SampleContext context;

	@BeforeClass
	public void setUp() {
		context = new PRE_FetchSampleData().getContext();
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

	@Test
	public void SAMPLE01_LoginTest() {
		log("=== SAMPLE-01 Smoke Test Started ===");

		log("--- Step 1: Navigate to Login Page ---");
		driver.get(context.getBaseUrl() + "/login");

		log("--- Step 2: Enter Credentials ---");
		SampleFunctions.enterUsername(context.getUsername());
		SampleFunctions.enterPassword(context.getPassword());

		log("--- Step 3: Click Login ---");
		SampleFunctions.clickLogin();

		log("=== SAMPLE-01 Smoke Test Completed ===");
	}
}
