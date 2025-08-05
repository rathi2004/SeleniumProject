package Testing;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Iframe {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\rathi.prabhae\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/");
		driver.manage().window().maximize();
		
		WebElement element=driver.findElement(By.linkText("Hovers"));
		Actions a=new Actions(driver);
		a.moveToElement(element).perform();
		driver.findElement(By.linkText("Frames")).click();
		driver.findElement(By.linkText("iFrame")).click();
		
		driver.switchTo().frame("mce_0_ifr");
		WebElement str=driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]"));
		System.out.println(str.getText());
		
		Thread.sleep(3000);
//		Alert b=driver.switchTo().alert();
//		b.accept();
//		String str=driver.switchTo().alert().getText();
		driver.close();
		
	}

}
