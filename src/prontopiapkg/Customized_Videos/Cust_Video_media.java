package prontopiapkg.Customized_Videos;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cust_Video_media {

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
		Thread.sleep(5000);
		driver.findElement(By.linkText("Create a New Video")).click();
		driver.findElement(By.linkText("Customize a Video")).click();
		driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div/div/div/div/div/button[2]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id=\"mat-input-1\"]")).clear();
	    driver.findElement(By.xpath("//*[@id=\"mat-input-1\"]")).sendKeys("20sec");
	    driver.findElement(By.xpath("//*[@id=\"dropdownMenuButton1\"]")).click();
	    driver.findElement(By.xpath("//*[@id=\"selectpreff\"]/div/div[1]/ul/li[3]/a")).click();
	    Thread.sleep(8000);
	    driver.findElement(By.xpath("//*[@id=\"container-view\"]/div[2]/nz-collapse/nz-collapse-panel/div[2]/div/div/li/section/div[1]/div/button")).click();
	    Thread.sleep(8000); 
	    driver.findElement(By.xpath("//*[@id=\"container-view\"]/div[4]/button")).click();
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
	    String absoluteFilePath = "C:\\Users\\MrLaptop\\Downloads\\apple-logo-png-dallas-shootings-don-add-are-speech-zones-used-411.png"; 
	    driver.findElement(By.xpath("//div[@id='pills-device']/div/input")).sendKeys(absoluteFilePath);
	    Thread.sleep(5000);
	    driver.findElement(By.linkText("Next")).click();
	    Thread.sleep(5000);
	    driver.findElement(By.linkText("Next")).click();
	    Thread.sleep(5000);
    	driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/form/div[1]/div/div/div/div/div/input")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/form/div[1]/div/div/div/div/div/input")).sendKeys("This is my tag line");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"website-address \"]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"website-address \"]")).sendKeys("www.tm.com/");
		driver.findElement(By.linkText("Preview")).click();
		Thread.sleep(90000);
		driver.findElement(By.linkText("Back")).click();
	}

}
