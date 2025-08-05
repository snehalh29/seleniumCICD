package snehalPractice.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponent;

public class orderPage extends AbstractComponent {

	WebDriver driver;
	
	public orderPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(css="tr td:nth-child(3)")
	private List<WebElement> productNames;

	@FindBy(css=".totalRow button")
	WebElement checkoutEle;
	
	public Boolean VerifyOrderDisplay(String productName)
	{
		Boolean match =productNames.stream().anyMatch(Product->
		Product.getText().equalsIgnoreCase(productName));
		return match;
		
	}
	
	public CheckOutPage goToCheckout()
	{
		checkoutEle.click();
		return new CheckOutPage(driver);
	}
}