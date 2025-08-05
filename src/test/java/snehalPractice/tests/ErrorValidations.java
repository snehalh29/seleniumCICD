package snehalPractice.tests;

import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

import snehalPractice.TestComponents.BaseTest;
import snehalPractice.TestComponents.Retry;
import snehalPractice.pageObjects.CheckOutPage;
import snehalPractice.pageObjects.ConfirmationPage;
import snehalPractice.pageObjects.LandingPage;
import snehalPractice.pageObjects.ProductCatalogue;
import snehalPractice.pageObjects.cartPage;

public class ErrorValidations extends BaseTest {
	
	@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException
	{
		String productName = "ZARA COAT 3";
		LandingPage lp=launchApplication();
		ProductCatalogue p = lp.loginApplication("testing@1234.com", "Deember@2023#26");
		Assert.assertEquals("Incorrect email or password", lp.getErrorMessage());
	}
	
	@Test
	public void ProductErrorValidation() throws IOException
	{
	String productName = "ZARA COAT 3";
	LandingPage lp=launchApplication();
	ProductCatalogue p = lp.loginApplication("snehaltesting@1234.com", "December@2023#26");
	driver.manage().window().maximize();
	p.addProductToCart(productName);
	driver.manage().window().maximize();
	cartPage cp =  p.goToCartPage();
	Boolean match = cp.VerifyProductDisplay("ZARA COAT 33");
	Assert.assertFalse(match);
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("window.scrollBy(0, 500);"); // Scrolls down by 500 pixels
	
}
	

}
