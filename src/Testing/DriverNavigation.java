package Testing;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DriverNavigation {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\rathi.prabhae\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://accounts.google.com");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		String loginurl=driver.getCurrentUrl();
		
		WebElement element=driver.findElement(By.xpath("//*[@id=\"yDmH0d\"]/c-wiz/div/div[3]/div/div[2]/div/div/div[1]/div/button/span"));
		element.click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//span[@jsname='K4r5Ff']")).click();
		
		
		Thread.sleep(5000);
		
		System.out.println("Page Title: "+driver.getTitle());
		System.out.println("Create Account URL : "+driver.getCurrentUrl());
			
		Thread.sleep(3000);
			
		
		driver.findElement(By.name("firstName")).sendKeys("Rathi");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='lastName']")).sendKeys("Prabha");
		Thread.sleep(3000);
		
		
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/c-wiz/div/div[3]/div/div/div/div/button/span")).click();
		Thread.sleep(3000);
		
		String a=driver.getCurrentUrl();
		
		driver.navigate().back();
		Thread.sleep(3000);
		driver.navigate().forward();
		
		Thread.sleep(3000);
		driver.navigate().to(loginurl);
		
		Thread.sleep(3000);
		driver.navigate().to(a);
		Thread.sleep(3000);
		
		driver.navigate().refresh();
		
		if(driver.getTitle().matches("Create your Google Account")) {
			
			System.out.println("Automation Testing in Create your Google Account");
		}
		System.out.println("Create Account URL : "+driver.getCurrentUrl());
		
		Thread.sleep(2000);
		
	}

}
