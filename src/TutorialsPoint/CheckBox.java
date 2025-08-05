package TutorialsPoint;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBox {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\rathi.prabhae\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[@class='accordion-button collapsed']")).click();
		driver.findElement(By.linkText("Check Box")).click();
		
		List<WebElement> al=driver.findElements(By.xpath("//span[@class='plus']"));
		Thread.sleep(3000);
		for(WebElement c:al) {
			driver.findElement(By.xpath("//span[@class='plus']")).click();
			Thread.sleep(3000);
		}
		driver.findElement(By.xpath("//input[@id='c_io_1']")).click();
		driver.findElement(By.xpath("//input[@id='c_io_2']")).click();
		driver.findElement(By.xpath("//input[@id='c_io_3']")).click();
		driver.findElement(By.xpath("//input[@id='c_io_4']")).click();
		
		Thread.sleep(3000);
		driver.close();
	}

}
