package YuvarajPOMpattern.Abstractcomponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import YuvarajPOMpattern.Cartpage;

public class Abstractcomponents {

	WebDriver driver;
	public Abstractcomponents(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
		
			}
	
	@FindBy(css="[routerlink*='cart']")
	WebElement Cartheader;
	@FindBy(css="[routerlink*='myorders']")
	WebElement OrderHeader;
	
	

	public void waitforelementtoAppear(By findBy)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(findBy));
	}
	
	public void waitforWebelementtoAppear(WebElement findBy)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(findBy));
	}
	
	public void waitforelementtoDisAppear(WebElement ele)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.invisibilityOf(ele));

	}
	
	public Cartpage goToCartPage () {
		
		Cartheader.click();
		Cartpage cartpage= new Cartpage(driver);
		return cartpage;
		
	}
	
	public void goToOrdersPage() {
		OrderHeader.click();
		return ;
		
	}
}
