package jaaaaa112;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		driver.get("https://testautomationpractice.blogspot.com/");
		//mouse actions
		WebElement desk=driver.findElement(By.cssSelector("button.dropbtn"));
		Actions act =new Actions(driver);
		act.moveToElement(desk).click().build().perform();
		
		WebElement doublec=driver.findElement(By.xpath("//button[@ondblclick='myFunction1()']"));
		
		act.doubleClick(doublec).click().build().perform();
		
		WebElement dra=driver.findElement(By.xpath("//p[text()='Drag me to my target']"));
		WebElement drp=driver.findElement(By.id("droppable"));
		act.dragAndDrop(dra,drp).build().perform();
		
		driver.findElement(By.id("name")).sendKeys("welcome");
		Thread.sleep(1000);
		
		//keyboard actions
		
		act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).build().perform();
		act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).build().perform();
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).build().perform();
		act.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).build().perform();
		//full page screenshot
		 
		
		  TakesScreenshot ts=(TakesScreenshot) driver;    
		  File sourcefile=ts.getScreenshotAs(OutputType.FILE);
		  File targetfile=new File("C:\\Users\\siddam anilkumar\\eclipse-workspace\\jaaaaa11\\screenshots\\fullpage.png");
		  sourcefile.renameTo(targetfile);
		//selected elemnet screenshot
		  
		   WebElement Home=driver.findElement(By.id("HTML12"));
		   File source=Home.getScreenshotAs(OutputType.FILE);
		   File target=new File("C:\\\\Users\\\\siddam anilkumar\\\\eclipse-workspace\\\\jaaaaa11\\\\screenshots\\\\element.png");
		   source.renameTo(target);

		

	}

}
