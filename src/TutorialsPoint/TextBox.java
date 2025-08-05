package TutorialsPoint;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextBox {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\rathi.prabhae\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[@class='accordion-button collapsed']")).click();
		driver.findElement(By.linkText("Text Box")).click();
		driver.findElement(By.xpath("//input[@id='fullname']")).sendKeys("RATHI PRABHA");
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("rathiprabha31@gmail.com");
		driver.findElement(By.xpath("//textarea[@id='address']")).sendKeys("12q,hcltech, chennai");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Rathi@31");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(6000);
		
		driver.close();
		
		

	}

}
