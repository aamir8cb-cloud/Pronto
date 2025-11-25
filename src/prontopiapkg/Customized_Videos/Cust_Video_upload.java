package prontopiapkg.Customized_Videos;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cust_Video_upload {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
	    WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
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
		Thread.sleep(7000);
		driver.findElement(By.linkText("Create a New Video")).click();
		driver.findElement(By.linkText("Customize a Video")).click();
		driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/div/div[1]/div/button[1]")).click();
		driver.findElement(By.xpath("//*[@id=\"pills-device\"]/div/input")).clear();
		String absoluteFilePath1 = "C:\\Users\\MrLaptop\\Downloads\\Mountains\\pexels_videos_2815411 (2160p).mp4"; 
	    driver.findElement(By.xpath("//*[@id=\"pills-device\"]/div/input")).sendKeys(absoluteFilePath1);
	//    driver.findElement(By.xpath("//div[@id='container-view']/div[2]/nz-collapse/nz-collapse-panel/div[2]/div/div/li/section/div/div/button")).click();
	//    driver.findElement(By.xpath("//div[@id='container-view']/div[4]/button")).click();
	    Thread.sleep(7000);
	    driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/div/div[2]/div/div[1]/button")).click();
	    Thread.sleep(10000);
        driver.findElement(By.id("new-video")).click();
	    driver.findElement(By.id("new-video")).sendKeys("SAP-2");
	    driver.findElement(By.linkText("Next")).click();
	    driver.findElement(By.linkText("Add a Keyword")).click();
	    driver.findElement(By.xpath("//input[@type='text']")).clear();
	    driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Rivers");
        driver.findElement(By.id("custom-button-svg")).click();
	    driver.findElement(By.xpath("//div[@id='pills-device']/div/input")).clear();
	    String absoluteFilePath = "C:\\Users\\MrLaptop\\Downloads\\Logos\\images (17).png"; 
	    driver.findElement(By.xpath("//div[@id='pills-device']/div/input")).sendKeys(absoluteFilePath);
	    Thread.sleep(10000);
	    driver.findElement(By.linkText("Next")).click();
	    Thread.sleep(10000);
	    driver.findElement(By.linkText("Next")).click();
	    Thread.sleep(10000);
    	driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/form/div[1]/div/div/div/div/div/input")).click();
		Thread.sleep(500);
		driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/form/div[1]/div/div/div/div/div/input")).sendKeys("This is my tag line");
		Thread.sleep(500);
		driver.findElement(By.xpath("//*[@id=\"website-address \"]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"website-address \"]")).sendKeys("www.tm.com/");
		driver.findElement(By.linkText("Preview")).click();
		Thread.sleep(120000);
		driver.findElement(By.linkText("Back")).click();
	}

}
