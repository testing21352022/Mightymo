package org.runner;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.page.Login;
import org.page.Product;
import org.page.Registration;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Runner extends Registration {
	SoftAssert soft = new SoftAssert();

	@BeforeClass(groups = { "smoke" })
	private void browserLunch() {

		browserlunch();
		urlLunch("https://metawebs.com.au/mightymo/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		// Title Verification

		String actualTitle = driver.getTitle();
		String expectedTitle = "Industry-Leading Sheds | Carports | online retailer | import company | Australia";
		
		Assert.assertEquals(actualTitle, expectedTitle);
		

	}

	@Test(enabled = false)
	private void Registration() {

		// URL verification
		String actualURL = driver.getCurrentUrl();
		String expectedURL = "https://metawebs.com.au/mightymo/";
		soft.assertEquals(actualURL, expectedURL, "URL has been not verified");
		Registration R = new Registration();

//		driver.findElement(By.xpath("//button[@class='mfp-close']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		Login l = new Login();
		l.getLoginBtn().click();

		String actualTitle1 = driver.getTitle();
		String expectedTitle1 = "My Account";
		soft.assertEquals(actualTitle1, expectedTitle1, "Title has been not verified");
		R.getCreatLogin().click();
		R.getFirstName().sendKeys("Test");
		R.getLastName().sendKeys("Test");
		R.getPhnNumber().sendKeys("54165468464654");

		WebElement value = driver.findElement(By.id("reg_billing_phone"));
		String size = value.getAttribute("value");
		int msize = size.length();
		if (msize == 10) {
			System.out.println("Mobile number 10 digit validation completed -" + size);
		} else {
			System.out.println("Mobile number 10 digit validation not completed -" + size);

		}

		R.getAdd1().sendKeys("2/282/284 Chesterville Rd,Moorabbin VIC 3189");
		R.getCity().sendKeys("Sydney");
		R.getPostCode().sendKeys("600046");
		R.getCountry().click();
		Select s = new Select(driver.findElement(By.id("reg_billing_country")));
		s.selectByValue("Australia");
		R.getState().click();
		Select s1 = new Select(driver.findElement(By.id("reg_billing_state")));
		s1.selectByValue("SA");
		R.getEmail().sendKeys("testing21352022@gmail.com");
		R.getPassword().sendKeys("Test@!12345");
//		R.getRegister().click();
		String actualURL1 = driver.getCurrentUrl();
		String expectedURL1 = "https://metawebs.com.au/mightymo/my-account/";
		soft.assertEquals(actualURL1, expectedURL1, "Creation url has been verified");

	}

	

//	@Test(groups = { "smoke" })
//	private void login() {
//
////		File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
////		File destinationFile = new File("Screenshorts/screenshot_" + timestamp() +".png");
////		try {
////			FileUtils.copyFile(screenshotFile, destinationFile);
////		} catch (Exception e) {
////			e.printStackTrace();
////		}
//
//		driver.findElement(By.xpath("//button[@class='mfp-close']")).click();
//		Login l = new Login();
//		l.getLoginBtn().click();
//		l.getUsername().sendKeys("testing21352022@gmail.com");
//		l.getPassword().sendKeys("Test@!12345");
//		l.getBtnLogin().click();
//
//		// Url verification for My account
//		String actualUrl = driver.getCurrentUrl();
//		String expectedUrl = "https://metawebs.com.au/mightymo/my-account/";
//		soft.assertEquals(actualUrl, expectedUrl);
//
//		// Title verification for My account
//		String actualtitle = driver.getTitle();
//		String expectedTitle = "Mt account";
//		soft.assertEquals(actualtitle, expectedTitle);
//
//		driver.findElement(By.xpath("(//a[@class='elementor-item'])[7]")).click();
//
//	}
	
	@Test(groups = { "smoke" }, dataProvider = "LoginData")
	private void login1(String username, String password) {

//		File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//		File destinationFile = new File("Screenshorts/screenshot_" + timestamp() +".png");
//		try {
//			FileUtils.copyFile(screenshotFile, destinationFile);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}

//		driver.findElement(By.xpath("//button[@class='mfp-close']")).click();
		Login l = new Login();
		l.getLoginBtn().click();
		l.getUsername().sendKeys(username);
		l.getPassword().sendKeys(password);
		l.getBtnLogin().click();

		// Url verification for My account
		String actualUrl = driver.getCurrentUrl();
		String expectedUrl = "https://metawebs.com.au/mightymo/my-account/";
		soft.assertEquals(actualUrl, expectedUrl);

		// Title verification for My account
		String actualtitle = driver.getTitle();
		String expectedTitle = "Mt account";
		soft.assertEquals(actualtitle, expectedTitle);

		driver.findElement(By.xpath("(//a[@class='elementor-item'])[7]")).click();

	}

	@Test(groups = { "smoke" })
	private void product() throws InterruptedException {

		Product p = new Product();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView();", p.getStorageSheds());
		p.getStorageSheds().click();
//		js.executeScript("arguments[0].scrollIntoView();", p.getProduct1());
		p.getProduct1().click();
		Select s = new Select(p.getProductColour());
		s.selectByValue("Cream");
		Select s1 = new Select(p.getFrsf());
		s1.selectByValue("Floor Raising Support Frame (+AU$40.00)");
		Select s2 = new Select(p.getAddDoor());
		s2.selectByValue("Door (+AU$100.00)");
		Select s3 = new Select(p.getSunlite());
		s3.selectByValue("Sunlite? (+AU$60.00)");
		p.getQtyBtn().click();
		p.getAddtoCart().click();
		Thread.sleep(5000);
		p.getViewCart().click();
		p.getShipping().click();
		Thread.sleep(3000);
		p.getCheckOut().click();

	}
	
	@DataProvider(name = "LoginData")
	 Object[][] logindata() {
		
		Object data[][] = { { "testing21352022@gmail.com", "Test@!12345" }};


		return data;
	}

	@AfterClass
	private void quit() {
		browserQuit();
	}

}
