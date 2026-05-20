package YuvarajPOMpattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import YuvarajPOMpattern.Abstractcomponents.Abstractcomponents;

public class Checkoutpage extends Abstractcomponents  {
	
WebDriver driver;
	
	public Checkoutpage (WebDriver driver) {
		super(driver);
		this.driver =driver;
		PageFactory.initElements(driver, this);
			
	}
    	@FindBy (css=".action__submit")
    	WebElement submit;

    	@FindBy(css="[placeholder='Select Country']")
    	WebElement Country;
    	
    	@FindBy(xpath="(//button[@type='button'])[2]")
    	WebElement selectcountry;
    	
    	By results = By.cssSelector(".ta-results");
    	
	
    	public void selectcountry(String countryname) {
    		
    		
    		Actions a = new Actions(driver);
    		a.sendKeys(Country,countryname).build().perform();
    		waitforelementtoAppear (By.cssSelector(".ta-results"));
    		selectcountry.click();
    		
    	}
    	
    	public Confirmationpage Submitorder() {
    		
    		submit.click();
    		return new Confirmationpage(driver);
    		
    	}
    	
}


