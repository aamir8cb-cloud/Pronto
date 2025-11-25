package prontopiapkg.AR_Video_Creation;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Create_Video_AR_15sec_Bold_Portrait {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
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
        Thread.sleep(5000);
        driver.findElement(By.xpath("//a[@id='navbarDropdown']/img[2]")).click();
        driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Create a New Video'])[1]/following::a[1]")).click();
        driver.findElement(By.id("new-video")).click();
        driver.findElement(By.id("new-video")).clear();
        driver.findElement(By.id("new-video")).sendKeys("New Automated Video - 15 sec - Aspect Ratio - Portrait");
        driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/div[1]/div/form/div[3]/div/div/label[2]/div/span")).click();
        driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/div[1]/div/form/div[4]/div/div/label[5]/div/span")).click();
        driver.findElement(By.xpath("//button[@type='button']")).click();
        driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/div[1]/div/form/div[5]/div/div/ul/li[4]/a/div[2]")).click();
        driver.findElement(By.linkText("Next")).click();
        Thread.sleep(5000);
        driver.findElement(By.linkText("Add a Keyword")).click();
        driver.findElement(By.xpath("//input[@type='text']")).clear();
        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Education");
        driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div/div/div/div/div[2]/div/div")).click();
        driver.findElement(By.id("use-logo")).click();
        driver.findElement(By.id("custom-button-svg")).click();
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        driver.findElement(By.id("checkboxNoLabel")).click();
        driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div/div/div/div/div[4]/div[2]/div[2]/div/ul[2]/li/div/input")).click();
        driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div/div/div/div/div[4]/div[2]/div[2]/div")).click();
        driver.findElement(By.linkText("Next")).click();
        Thread.sleep(5000);
        driver.findElement(By.linkText("Next")).click();
        Thread.sleep(3000);
        driver.findElement(By.id("titleName")).clear();
        driver.findElement(By.id("titleName")).sendKeys("Your Story Begins Here");
        driver.findElement(By.linkText("4s")).click();
        driver.findElement(By.id("titleName")).clear();
        driver.findElement(By.id("titleName")).sendKeys("Dream Home, Personalized");
        driver.findElement(By.linkText("9s")).click();
        driver.findElement(By.id("titleName")).clear();
        driver.findElement(By.id("titleName")).sendKeys("embrace the possibilities");
        driver.findElement(By.id("checkAll")).click();
        driver.findElement(By.linkText("Next")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div[2]/div[3]/app-video-voice-over-selection/div/div/div[3]/div[2]/textarea")).click();
        driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div[2]/div[3]/app-video-voice-over-selection/div/div/div[3]/div[2]/textarea")).click();
        driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div[2]/div[3]/app-video-voice-over-selection/div/div/div[3]/div[2]/textarea")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div[2]/div[3]/app-video-voice-over-selection/div/div/div[3]/div[2]/textarea")).clear();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div[2]/div[3]/app-video-voice-over-selection/div/div/div[3]/div[2]/textarea")).sendKeys("This is a new aspect ratio video of Portrait of 15 sec duration. This is an automated generated video");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div[2]/div[3]/app-video-voice-over-selection/div/div/div[3]/div[3]/div/button")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div[2]/div[3]/app-video-voice-over-selection/div/div/div[3]/div[4]/div/div/div/img")).click();
        driver.findElement(By.linkText("Next")).click();
        Thread.sleep(5000);
        driver.findElement(By.linkText("Preview")).click();
        Thread.sleep(60000);
        driver.findElement(By.linkText("Back")).click();
	}

}
