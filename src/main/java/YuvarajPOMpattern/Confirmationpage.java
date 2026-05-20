package YuvarajPOMpattern;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import YuvarajPOMpattern.Abstractcomponents.Abstractcomponents;

public class Confirmationpage extends Abstractcomponents {

	
WebDriver driver;
	
	public Confirmationpage (WebDriver driver) {
		super(driver);
		this.driver =driver;
		PageFactory.initElements(driver, this);
			
	}
	
	@FindBy(css="h1[class=\\\"hero-primary\\\"]")
	WebElement Confirmationpage;

	public String getConfirmationmessage() {
		return Confirmationpage.getText();
	}

}
