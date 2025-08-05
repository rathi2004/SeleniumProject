package TutorialsPoint;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Buttons {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\rathi.prabhae\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[@class='accordion-button collapsed']")).click();
		driver.findElement(By.linkText("Buttons")).click();
		
		
		WebElement click=driver.findElement(By.xpath("//button[@class='btn btn-primary']"));
		click.click();
		if(click.isDisplayed()) {
				
			WebElement text=driver.findElement(By.xpath("//*[@id=\"welcomeDiv\"]"));
				System.out.println(text.getText());
		}
		
		Actions action=new Actions(driver);
		WebElement doubleClick=driver.findElement(By.xpath("//button[@class='btn btn-success']"));
		action.doubleClick(doubleClick).perform();
		
		if(doubleClick.isDisplayed()) {
			
			WebElement text=driver.findElement(By.xpath("//*[@id=\"doublec\"]"));
			System.out.println(text.getText());
		}
		
		WebElement rightClick=driver.findElement(By.xpath("//button[@class='btn btn-secondary']"));
		action.contextClick(rightClick).perform();
		if(rightClick.isDisplayed()) {
			System.out.println("Right Clicked Performed");
		}
		driver.close();

	}

}
