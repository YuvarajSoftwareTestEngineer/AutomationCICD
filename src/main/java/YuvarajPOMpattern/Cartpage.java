package YuvarajPOMpattern;



import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import YuvarajPOMpattern.Abstractcomponents.Abstractcomponents;

public class Cartpage extends Abstractcomponents{

WebDriver driver;
	
	public Cartpage(WebDriver driver) {
		super(driver);
		this.driver =driver;
		PageFactory.initElements(driver, this);
			
	}
	
	@FindBy(css=".totalRow button")
 	WebElement Checkoutele;
 	
 	@FindBy(css=".cartSection h3")
 	private List<WebElement> cartproducts;
 	
	
	public Boolean verifyProductDisplay(String Productname) {
		
		Boolean match = cartproducts.stream().anyMatch(cartproduct -> cartproduct.getText().equals(Productname));
		return match;
	}
	

	
	public Checkoutpage goToCheckOut() {
		Checkoutele.click();
		return new Checkoutpage(driver);
		
	}
	
	
}
