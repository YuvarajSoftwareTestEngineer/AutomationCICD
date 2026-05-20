package Yuvarajseleniumlearning.SeleniumFrameWorkdesign;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandaloneDesigns {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.id("userEmail")).sendKeys("yuvarajr672@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Pass123");
		driver.findElement(By.id("login")).click();

		List<WebElement> Productslist = driver.findElements(By.cssSelector("div[class*='mb-3']"));

		for (int i = 0; i < Productslist.size(); i++) {
			String Name = Productslist.get(i).getText();
			if (Name.contains("ZARA COAT 3")) {
				driver.findElements(By.xpath("//button[@class=\"btn w-10 rounded\"]")).get(i).click();

			}
		}
		 
		WebDriverWait wait = new WebDriverWait (driver,Duration.ofSeconds(10));  
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		List<WebElement> verifyproduct = driver.findElements(By.cssSelector("div.cartSection h3"));
		
		boolean matchfound=false;
				
		for(int i=0;i<verifyproduct.size();i++) {
			String CartName= verifyproduct.get(i).getText();
			if(CartName.contains("ZARA COAT 3")) {				
				matchfound=true;
            break;
			}
			Assert.assertTrue(matchfound, "Product not found in cart");
		}
		
		driver.findElement(By.cssSelector(".totalRow button")).click();
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.cssSelector("input[placeholder=\"Select Country\"]")),"india").build().perform();
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy((By.cssSelector(".ta-results"))));
		driver.findElement(By.xpath("(//button[@class=\"ta-item list-group-item ng-star-inserted\"])[2]")).click();
		
		driver.findElement(By.cssSelector("a[class='btnn action__submit ng-star-inserted']")).click();
		System.out.println(driver.findElement(By.cssSelector("h1.hero-primary")).getText());
		
	}
	


}
