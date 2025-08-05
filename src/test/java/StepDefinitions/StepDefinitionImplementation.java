package StepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import snehalPractice.TestComponents.BaseTest;
import snehalPractice.pageObjects.CheckOutPage;
import snehalPractice.pageObjects.ConfirmationPage;
import snehalPractice.pageObjects.LandingPage;
import snehalPractice.pageObjects.ProductCatalogue;
import snehalPractice.pageObjects.cartPage;

public class StepDefinitionImplementation extends BaseTest {
	
	public LandingPage lp;
	public ProductCatalogue p;
	public cartPage cp;
	public ConfirmationPage page;
	 
	@Given("I landed on ECommerce page")
	public void I_landed_on_ECommerce_page() throws IOException
	{
		launchApplication()	;
	}
	
	@Given("^Logged in with username (.+) and (.+)$")
	public void logged_in_username_and_password(String username, String password)
	{
		ProductCatalogue p = lp.loginApplication(username,password);
	}

	@When("^I add product (.+) from Cart$")
	public void add_product_to_cart(String productName)
	{
		List<WebElement> products = p.getProductList();
		p.addProductToCart(productName);
	}
	
	@When("^Checkout (.+) and submit the order$")
	public void checkout_submit_order(String productName)
	{
		cp =  p.goToCartPage();
		Boolean match = cp.VerifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckOutPage co = cp.goToCheckout();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500);"); // Scrolls down by 500 pixels
		co.selectCountry("india");
		page = co.submitOrder();
	}
	
	
	 //Then "Thankyou for the order." message is displayed on Confirmation Page
	 @Then("{string} message is displayed on ConfirmationPage")
	 public void message_displayed_confirmation_page(String string)
	 {
		 String confirmMessage = page.VerifyConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
		System.out.println(confirmMessage);
		}
	 
	 
	 @Then("^\"([^\"]*)\" message is displayed$")
	 public void something_message_is_displayed(String strArg1) throws Throwable
	 {
			Assert.assertEquals(strArg1,lp.getErrorMessage());

	 }
}
