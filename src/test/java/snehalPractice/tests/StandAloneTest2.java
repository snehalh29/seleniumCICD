package snehalPractice.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import snehalPractice.TestComponents.BaseTest;
import snehalPractice.pageObjects.CheckOutPage;
import snehalPractice.pageObjects.ConfirmationPage;
import snehalPractice.pageObjects.LandingPage;
import snehalPractice.pageObjects.ProductCatalogue;
import snehalPractice.pageObjects.cartPage;
import snehalPractice.pageObjects.orderPage;

public class StandAloneTest2 extends BaseTest {

	String productName = "ZARA COAT 3";

		@Test(dataProvider="getData",groups= {"Purchase"})
		public void submitOrder(HashMap<String,String>input) throws IOException
		{
		LandingPage lp=launchApplication();
		ProductCatalogue p = lp.loginApplication(input.get("email"), input.get("password"));
		driver.manage().window().maximize();
		List<WebElement> products = p.getProductList();
		p.addProductToCart(input.get("product"));
		driver.manage().window().maximize();
		cartPage cp =  p.goToCartPage();
		Boolean match = cp.VerifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckOutPage co = cp.goToCheckout();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500);"); // Scrolls down by 500 pixels
		co.selectCountry("india");
		ConfirmationPage page = co.submitOrder();
		String confirmMessage = page.VerifyConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
		System.out.println(confirmMessage);
	}
		
		@Test(dependsOnMethods= {"submitOrder"})
		public void OrderHistoryTest()
		{
			ProductCatalogue p = lp.loginApplication("snehal@1234.com", "December@2023#26");
			orderPage op=p.goToOrdersPage();
			Assert.assertTrue(op.VerifyOrderDisplay(productName));

		}
		
		
		
		
		@DataProvider
		public Object[][] getData() throws IOException
		{
			
			List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\snehalPractice\\data\\PurchaseOrder.json");
			return new Object[][] {{data.get(0)},{data.get(1)}};
		}
		//To verify ZARA COAT 3 is displaying in orders page
		
		//HashMap<String,String> map = new HashMap<String,String>();
		/*
		 * map.put("email","testing@1234.com"); map.put("password", "December@2023#26");
		 * map.put("product", "ZARA COAT 3");
		 * 
		 * HashMap<String,String> map1 = new HashMap<String,String>();
		 * map1.put("email","snehal@1234.com"); map1.put("password",
		 * "December@2023#26"); map1.put("product", "ADIDAS ORIGINAL");
		 */
	

}