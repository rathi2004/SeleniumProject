package TutorialsPoint;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioBox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\rathi.prabhae\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[@class='accordion-button collapsed']")).click();
		driver.findElement(By.linkText("Radio Button")).click();
		
		driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[1]/input")).click();
		
		WebElement radio=driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[5]/input"));
		if(radio.isEnabled()) {
			System.out.print("Radio button is Enabled");
		}
		else {
			
			System.out.print("Radio button is Disabled");
		}
		driver.close();

	}

}
