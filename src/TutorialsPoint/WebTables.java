package TutorialsPoint;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

class AddEmployee{
	
	void addDetails(WebDriver driver) throws InterruptedException {
		
		driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[1]/span[1]/button")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id=\"firstname\"]")).sendKeys("Rathi Prabha");
		driver.findElement(By.xpath("//input[@id='lastname']")).sendKeys("Elenseralathan");
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("rathiprabha31@gmail.com");
		driver.findElement(By.xpath("//input[@id='age']")).sendKeys("2105");
		driver.findElement(By.xpath("//input[@id='salary']")).sendKeys("3000000000000000000000");
		driver.findElement(By.xpath("//input[@id='deparment']")).sendKeys("Automation Testing");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
	}
}
class Delete{
	
	void deleteEmployee(WebDriver driver) throws InterruptedException {
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[2]/table/tbody/tr[1]/td[7]/a[2]")).click();
		
	}

	
}
class EditEmployee{

	public void editEmployee(WebDriver driver) throws InterruptedException {
		
		driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[2]/table/tbody/tr[2]/td[7]/a[1]")).click();
		Thread.sleep(5000);
		WebElement element=driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[1]/div[1]/div/input"));
		element.sendKeys("Elenseralathan");
//		JavascriptExecutor js=(JavascriptExecutor)driver;
//		js.executeScript("arguments[0].value='Elenseralathan';", element);

		driver.findElement(By.xpath("//input[@value='Submit']"));
				
	}
	
}
public class WebTables {
	

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		AddEmployee obj=new AddEmployee();
		Delete d=new Delete();
		EditEmployee e=new EditEmployee();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\rathi.prabhae\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[@class='accordion-button collapsed']")).click();
		driver.findElement(By.linkText("Web Tables")).click();
		
		obj.addDetails(driver);
		
		d.deleteEmployee(driver);
		
		e.editEmployee(driver);
		
		Thread.sleep(5000);
		driver.close();
	}

}
