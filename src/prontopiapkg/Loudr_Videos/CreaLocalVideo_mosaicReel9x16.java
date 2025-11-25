package prontopiapkg.Loudr_Videos;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;

public class CreaLocalVideo_mosaicReel9x16 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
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
		driver.findElement(By.xpath("//a[@id='navbarDropdown']/img[3]")).click();
	    driver.findElement(By.linkText("Localize Existing Videos")).click();
	    Thread.sleep(5000);
	    driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/div[1]/div[1]/div/button[2]")).click();
	    Thread.sleep(5000);
	    driver.findElement(By.xpath("//*[@id=\"mat-input-2\"]")).clear();
	    driver.findElement(By.xpath("//*[@id=\"mat-input-2\"]")).sendKeys("MosaicTemplate_1080");
	    driver.findElement(By.xpath("//*[@id=\"dropdownMenuButton1\"]")).click();
	    driver.findElement(By.xpath("//*[@id=\"selectpreff\"]/div/div[1]/ul/li[3]/a")).click();
	    Thread.sleep(5000);
	    driver.findElement(By.xpath("//*[@id=\"container-view\"]/div[2]/nz-collapse/nz-collapse-panel/div[2]/div/div/li/section/div[1]/div/button")).click();
	    Thread.sleep(5000); 
	    driver.findElement(By.xpath("//*[@id=\"container-view\"]/div[4]/button")).click();
	    Thread.sleep(5000);
	    driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/div[1]/div[3]/div/ul/li[1]/a/img")).click();
	    Thread.sleep(5000);
	    driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/div[1]/div[4]/div/div/label[5]/div/span")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div/div/div[3]/app-locations-list/nav/div[2]/div/div[5]/nz-collapse/nz-collapse-panel/div[2]/div/ul/li[4]/div/div/div/input")).click();
	    driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div/div/div[3]/app-locations-list/nav/div[2]/div/div[5]/nz-collapse/nz-collapse-panel/div[2]/div/ul/li[5]/div/div/div/input")).click();
	    Thread.sleep(5000);
	    driver.findElement(By.linkText("Generate")).click();
	    driver.findElement(By.linkText("Ok")).click();
	//    driver.get("https://app.prontopia.com/my-videos/locationVideos");
	
//		driver.close();
	    // driver.quit();
	}

	}
