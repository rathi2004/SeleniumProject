package TutorialsPoint;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Screenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\rathi.prabhae\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/nestedframes.php");
		driver.manage().window().maximize();
		
		File firstSrc=((RemoteWebDriver) driver).getScreenshotAs(OutputType.FILE);
		File destination=new File("./snaps/img.png");
		FileHandler.copy(firstSrc, destination);
		
		
		WebElement element=driver.findElement(By.xpath("/html/body/div"));
		File secondSrc=element.getScreenshotAs(OutputType.FILE);
		File desti=new File("./snaps/img2.png");
		FileHandler.copy(secondSrc, desti);
		
		driver.close();

	}

}
