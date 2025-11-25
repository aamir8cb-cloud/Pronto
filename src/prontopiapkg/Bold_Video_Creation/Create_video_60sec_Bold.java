package prontopiapkg.Bold_Video_Creation;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Create_video_60sec_Bold {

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
        Thread.sleep(3000);
        driver.findElement(By.xpath("//a[@id='navbarDropdown']/img[2]")).click();
        driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Create a New Video'])[1]/following::a[1]")).click();
        driver.findElement(By.id("new-video")).click();
        driver.findElement(By.id("new-video")).clear();
        driver.findElement(By.id("new-video")).sendKeys("New Automated Video - 60 sec - Bold");
        driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/div[1]/div/form/div[3]/div/div/label[4]/div/span")).click();
        driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div/div/div/div/form/div[4]/div/div/label/div/span")).click();
        Thread.sleep(1000);
        driver.findElement(By.linkText("Next")).click();
        driver.findElement(By.linkText("Add a Keyword")).click();
        driver.findElement(By.xpath("//input[@type='text']")).clear();
        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Education");
        driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div/div/div/div/div[2]/div/div")).click();
        driver.findElement(By.linkText("Add a Keyword")).click();
        driver.findElement(By.xpath("//input[@type='text']")).clear();
        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Trends");
        driver.findElement(By.id("use-logo")).click();
        driver.findElement(By.id("custom-button-svg")).click();
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        driver.findElement(By.id("checkboxNoLabel")).click();
        driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div/div/div/div/div[4]/div[2]/div[2]/div/ul[2]/li/div/input")).click();
        Thread.sleep(1000);
        driver.findElement(By.linkText("Next")).click();
        Thread.sleep(1000);
        driver.findElement(By.linkText("Next")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("titleName")).clear();
        driver.findElement(By.id("titleName")).sendKeys("Our Story Begins");
        driver.findElement(By.xpath("//*[@id=\"Bold4\"]/div/a")).click();
        driver.findElement(By.id("titleName")).sendKeys("Discover Your Dream Home");
        driver.findElement(By.xpath("//*[@id=\"Bold8\"]/div/a")).click();
        driver.findElement(By.id("titleName")).sendKeys("Experience the difference");
        driver.findElement(By.xpath("//*[@id=\"Bold12\"]/div/a")).click();
        driver.findElement(By.id("titleName")).sendKeys("A Personalized Approach");
        driver.findElement(By.xpath("//*[@id=\"Bold16\"]/div/a")).click();
        driver.findElement(By.id("titleName")).sendKeys("Your Journey Starts");
        driver.findElement(By.xpath("//*[@id=\"Bold20\"]/div/a")).click();
        driver.findElement(By.id("titleName")).sendKeys("Where Ever Detail Matters");
        driver.findElement(By.xpath("//*[@id=\"Bold24\"]/div/a")).click();
        driver.findElement(By.id("titleName")).sendKeys("A home that fits your life style");
        driver.findElement(By.xpath("//*[@id=\"Bold28\"]/div/a")).click();
        driver.findElement(By.id("titleName")).sendKeys("Let us help you find home");
        driver.findElement(By.xpath("//*[@id=\"Bold32\"]/div/a")).click();
        driver.findElement(By.id("titleName")).sendKeys("Building Your Lagacy");
        driver.findElement(By.id("checkAll")).click();
        Thread.sleep(1000);
        driver.findElement(By.linkText("Next")).click();
        Thread.sleep(1000);
        driver.findElement(By.linkText("Next")).click();
        Thread.sleep(1000);
        driver.findElement(By.linkText("Preview")).click();
        Thread.sleep(150000);
        driver.findElement(By.linkText("Back")).click();
	}

}
