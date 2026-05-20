package YuvarajPOMpattern;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import YuvarajPOMpattern.Abstractcomponents.Abstractcomponents;

public class ProductPage extends Abstractcomponents{
	
	WebDriver driver;
	
	public ProductPage(WebDriver driver) {
		super(driver);
		this.driver =driver;
		PageFactory.initElements(driver, this);
			
	}
	
	
	@FindBy(css=".mb-3")
	List<WebElement> products;
	@FindBy(css=".ng-animating")
	WebElement Spinner;
	@FindBy(css="[routerlink*='cart']")
	WebElement Cartheader;
	
	
	By productsBy =By.cssSelector(".mb-3");
	By addtocart= By.cssSelector(".card-body button:last-of-type");
	By Toastmessage = By.cssSelector("#toast-container");
	
	
		
	public  List<WebElement> getproductList() {
		
		waitforelementtoAppear(productsBy);
		return products;

 }

	public WebElement getproductname(String Productname) {
		
		WebElement prod = getproductList() .stream().filter(product 
	-> product.findElement(By.cssSelector("b")).getText().equals(Productname)).findFirst().orElse(null);
		
		return prod;
	}
	
	public void addProductToCart(String Productname)
	{
		WebElement prod =getproductname(Productname);
		prod.findElement(addtocart).click();
		waitforelementtoAppear(Toastmessage);
		waitforelementtoDisAppear(Spinner);
		
	}



}


