package TutorialsPoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewWindowHandle {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\rathi.prabhae\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/browser-windows.php");
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Browser Windows"));
		String windowhandle=driver.getWindowHandle();
		System.out.println("Parent window"+windowhandle);
		driver.findElement(By.xpath("//button[@title='New Tab']")).click();
		
		Set<String> windowhandles=driver.getWindowHandles();
		System.out.println(windowhandles);
		List<String>al=new ArrayList<>(windowhandles);
		
		driver.switchTo().window(al.get(1));
		
		System.out.println("New Tab URL: "+driver.getCurrentUrl());
		System.out.println("New Tab Title : "+driver.getTitle());
		
		driver.switchTo().window(al.get(0));
		
		System.out.println("ParentTab URL : "+driver.getCurrentUrl());
		System.out.println("ParentTab Title : "+driver.getTitle());
		
		driver.close();
		
		Set<String> windowhandles2=driver.getWindowHandles();
		al.clear();
		al.addAll(windowhandles2);
		driver.switchTo().window(al.get(0));
		System.out.println(driver.getCurrentUrl());
		WebElement text=driver.findElement(By.xpath("/html/body/main/div/div"));
		System.out.println(text.getText());
		driver.close();

	}

}
