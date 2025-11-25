package prontopiapkg.Clean_Video_Creation;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Create_video_60sec_Clean {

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
        driver.findElement(By.id("new-video")).sendKeys("New Automated Video - 60 sec - Clean");
        driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/div[1]/div/form/div[3]/div/div/label[4]/div/span")).click();
        driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div/div/div/div/form/div[4]/div/div/label/div/span")).click();
        Thread.sleep(3000);
        driver.findElement(By.linkText("Next")).click();
        driver.findElement(By.linkText("Add a Keyword")).click();
        driver.findElement(By.xpath("//input[@type='text']")).clear();
        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Education");
        driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/div[1]/div/div[3]/div/div/ul/li[3]/a/img")).click();
        driver.findElement(By.linkText("Add a Keyword")).click();
        driver.findElement(By.xpath("//input[@type='text']")).clear();
        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Trends");
        Thread.sleep(3000);
        driver.findElement(By.id("use-logo")).click();
        driver.findElement(By.id("custom-button-svg")).click();
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        driver.findElement(By.id("checkboxNoLabel")).click();
        driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div/div/div/div/div[4]/div[2]/div[2]/div/ul[2]/li/div/input")).click();
        Thread.sleep(2000);
        driver.findElement(By.linkText("Next")).click();
        Thread.sleep(2000);
        driver.findElement(By.linkText("Next")).click();
        Thread.sleep(3000);
        driver.findElement(By.id("titleName")).clear();
        driver.findElement(By.id("titleName")).sendKeys("Reach Your Greatest Audience");
        driver.findElement(By.xpath("//*[@id=\"Clean2\"]/div/a")).click();
        driver.findElement(By.id("titleName")).sendKeys("Educated and Travel Savvy");
        driver.findElement(By.xpath("//*[@id=\"Clean3\"]/div/a")).click();
        driver.findElement(By.id("titleName")).sendKeys("90% Females");
        driver.findElement(By.xpath("//*[@id=\"Clean4\"]/div/a")).click();
        driver.findElement(By.id("titleName")).sendKeys("Unleash Your Creativity");
        driver.findElement(By.xpath("//*[@id=\"Clean5\"]/div/a")).click();
        driver.findElement(By.id("titleName")).sendKeys("Diverse and Inclusive");
        driver.findElement(By.xpath("//*[@id=\"Clean6\"]/div/a")).click();
        driver.findElement(By.id("titleName")).sendKeys("Artistic Insipiration");
        driver.findElement(By.xpath("//*[@id=\"Clean7\"]/div/a")).click();
        driver.findElement(By.id("titleName")).sendKeys("Exclusive Access");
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
