package TutorialsPoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

class NewTab{

	public void handleNewTab(WebDriver driver) {
		// TODO Auto-generated method stub
		String windowhandle=driver.getWindowHandle();
		System.out.println("Parent window"+windowhandle);
		driver.findElement(By.xpath("//button[@title='New Tab']")).click();
		
		Set<String> windowhandles=driver.getWindowHandles();
		System.out.println(windowhandles);
		List<String>al=new ArrayList<>(windowhandles);
		
		driver.switchTo().window(al.get(1));
		
		System.out.println("New Tab URL: "+driver.getCurrentUrl());
		System.out.println("New Tab Title : "+driver.getTitle());
		WebElement text=driver.findElement(By.xpath("/html/body/main/div/div"));
		System.out.println(text.getText());
		
		driver.close();
		
		Set<String> windowhandles2=driver.getWindowHandles();
		al.clear();
		
		al.addAll(windowhandles2);
		driver.switchTo().window(al.get(0));
		
		System.out.println("ParentTab URL : "+driver.getCurrentUrl());
		System.out.println("ParentTab Title : "+driver.getTitle());
		
		
	}
	
	
}
class NewWindow{

	public void handleNewWindow(WebDriver driver) {
		
		
		ArrayList<String>al=new ArrayList<>();
		driver.findElement(By.xpath("/html/body/main/div/div/div[2]/button[2]")).click();
		Set<String>windowhandles3=driver.getWindowHandles();
		al.addAll(windowhandles3);
		driver.switchTo().window(al.get(1));
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		driver.close();
		driver.switchTo().window(al.get(0));
		
	}
	
	
}
class Message{

	public void handleNewWindowMessage(WebDriver driver) {
		
		
		driver.findElement(By.xpath("/html/body/main/div/div/div[2]/button[3]")).click();
		Set<String>windowhandles4=driver.getWindowHandles();
		ArrayList<String>al=new ArrayList<>();
		al.addAll(windowhandles4);
		driver.switchTo().window(al.get(1));
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		WebElement text=driver.findElement(By.xpath("/html/body/main/div/div"));
		System.out.println(text.getText());
		driver.close();
		
		Set<String>windowhandles5=driver.getWindowHandles();
		al.clear();
		al.addAll(windowhandles5);
		driver.switchTo().window(al.get(0));
		
		driver.close();
		
		
	}
	
	
}

public class WindowHandeling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		NewTab obj=new NewTab();
		NewWindow win=new NewWindow();
		Message msg=new Message();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\rathi.prabhae\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/browser-windows.php");
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Browser Windows"));
		
		obj.handleNewTab(driver);
		win.handleNewWindow(driver);
		msg.handleNewWindowMessage(driver);
		
	}

}
