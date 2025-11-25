package prontopiapkg;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;

public class CreateVideo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("https://app.prontopia.com/login");
		WebElement emailBox = driver.findElement(By.id("email"));
		emailBox.clear();
		emailBox.sendKeys("tester13@email-temp.com");
		WebElement PasswordBox = driver.findElement(By.id("inputPassword"));
		PasswordBox.clear();
		PasswordBox.sendKeys("Password-0"); 
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
    	driver.findElement(By.xpath("/html/body/app-root/app-login/section/div/div[2]/div[2]/form/div[3]/div/div/div[1]/div/button")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.linkText("Create a New Video")).click();
		driver.findElement(By.xpath("/html/body/app-root/app-dashboard-myvideo/section/div/div/div[1]/div/div[2]/div/ul/li[1]/a")).click();
 		driver.findElement(By.xpath("//*[@id=\"new-video\"]")).sendKeys("My Automation Testing Video ");
		driver.findElement(By.xpath("/html/body/app-root/app-create-video-wizard/header/div/nav/div/div[2]/a[2]")).click();
		driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/div[1]/div/div[2]/div/div/a")).click();
		driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/div[1]/div/div[2]/div/div/div/input[1]")).sendKeys("Sports");
		driver.findElement(By.xpath("/html/body/app-root/app-create-video-wizard/header/div/nav/div/div[2]/a[2]")).click();
		driver.findElement(By.xpath("/html/body/app-root/app-create-video-wizard/header/div/nav/div/div[2]/a[2]")).click();
		driver.findElement(By.xpath("/html/body/app-root/app-create-video-wizard/header/div/nav/div/div[2]/a[2]")).click();
		driver.findElement(By.xpath("/html/body/app-root/app-create-video-wizard/header/div/nav/div/div[2]/a[2]")).click();
		driver.findElement(By.linkText("Preview")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(90));
		driver.findElement(By.linkText("Back")).click();
		
	
//		driver.close();
	    // driver.quit();
	}

	}
