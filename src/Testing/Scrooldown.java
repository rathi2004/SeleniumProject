package Testing;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Scrooldown {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\rathi.prabhae\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://testsheepnz.github.io/");
		
		driver.manage().window().maximize();
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,3250)");
		
		List<WebElement> al=driver.findElements(By.xpath("//div[@class='portfolio-caption']"));
		for(WebElement c:al) {
			
			System.out.println(c.getText());
		}
		
		
		driver.findElement(By.xpath("//*[@id=\"portfolio\"]/div[2]/div[6]")).click();
		js.executeScript("window.scrollBy(0,500)");
		
		driver.findElement(By.xpath("//input[@id='number1Field']")).sendKeys("5");
		driver.findElement(By.xpath("//input[@id='number2Field']")).sendKeys("5");
		
		Select operation=new Select(driver.findElement(By.name("selectOperation")));
		operation.selectByVisibleText("Multiply");
		
		driver.findElement(By.xpath("//input[@type='button']")).click();
		
		
		driver.navigate().refresh();
		
		driver.findElement(By.xpath("//input[@id='number1Field']")).sendKeys("5");
		driver.findElement(By.xpath("//input[@id='number2Field']")).sendKeys("1");
		
		Select operations=new Select(driver.findElement(By.name("selectOperation")));
		operations.selectByValue("3");
		
		driver.findElement(By.xpath("//input[@type='button']")).click();
		
		
		Thread.sleep(5000);
		
		driver.close();
		

	}

}
