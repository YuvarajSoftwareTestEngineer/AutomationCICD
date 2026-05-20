package YuvarajPOMpattern;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import YuvarajPOMpattern.Abstractcomponents.Abstractcomponents;

public class Landingpage extends Abstractcomponents{


		WebDriver driver;
		
		public Landingpage(WebDriver driver) {
			super(driver);
			this.driver=driver;
			PageFactory.initElements(driver,this);
			
		}
		
		//Elements 
		
		@FindBy (id="userEmail")
		WebElement userEmail;
		@FindBy(id="userPassword")
		WebElement userpassword;
		@FindBy(id="login")
		WebElement submit;
		
		@FindBy(css="[class*=fylInOut]")
		WebElement errormessage;
		
		//Actions method
		
		public ProductPage loginapplication (String Email, String password)
		{
			userEmail.sendKeys(Email);
			userpassword.sendKeys(password);
			submit.click();
			ProductPage productpage = new ProductPage(driver);
			return productpage;
		}
		
		public String getErrorMessage() {
			
			waitforWebelementtoAppear(errormessage);
			return errormessage.getText();
		}
		
		public void goTo()
		{
		   	 driver.get("https://rahulshettyacademy.com/client/");

		}
		
		
		
		
		

}
