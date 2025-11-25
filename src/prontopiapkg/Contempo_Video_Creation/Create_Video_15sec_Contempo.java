package prontopiapkg.Contempo_Video_Creation;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Create_Video_15sec_Contempo {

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
        driver.findElement(By.id("new-video")).sendKeys("New Automated Video - 15 sec - Contempo");
        driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/div[1]/div/form/div[3]/div/div/label[2]/div/span")).click();
        driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/div[1]/div/form/div[4]/div/div/label[5]/div/span")).click();
        Thread.sleep(2000);
        driver.findElement(By.linkText("Next")).click();
        Thread.sleep(3000);
        driver.findElement(By.linkText("Add a Keyword")).click();
        driver.findElement(By.xpath("//input[@type='text']")).clear();
        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Trade");
        driver.findElement(By.xpath("//*[@id=\"pills-tabContent\"]/div[1]/div/div/div[1]/div/div[3]/div/div/ul/li[4]/a/img")).click();
        Thread.sleep(3000);
        driver.findElement(By.id("use-logo")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("custom-button-svg")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("checkboxNoLabel")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//div[@id='pills-tabContent']/div/div/div/div/div/div[4]/div[2]/div[2]/div/ul[2]/li/div/input")).click();
        Thread.sleep(5000);
        driver.findElement(By.linkText("Next")).click();
        Thread.sleep(3000);
        driver.findElement(By.linkText("Next")).click();
        Thread.sleep(3000);
        driver.findElement(By.id("titleName")).click();
        driver.findElement(By.id("titleName")).clear();
        driver.findElement(By.id("titleName")).sendKeys("Every piece has a purpose");
        driver.findElement(By.linkText("4s")).click();
        driver.findElement(By.id("titleName")).clear();
        driver.findElement(By.id("titleName")).sendKeys("Fit Bit Luxe");
        driver.findElement(By.xpath("//article[@id='Contempo0-0']/div/div[2]/div/div[2]/input")).click();
        driver.findElement(By.xpath("//article[@id='Contempo0-0']/div/div[2]/div/div[2]/input")).clear();
        driver.findElement(By.xpath("//article[@id='Contempo0-0']/div/div[2]/div/div[2]/input")).sendKeys("$129.99");
        driver.findElement(By.xpath("//article[@id='Contempo0-0']/div/div[3]/div/div[2]/input")).click();
        driver.findElement(By.xpath("//article[@id='Contempo0-0']/div/div[3]/div/div[2]/input")).clear();
        driver.findElement(By.xpath("//article[@id='Contempo0-0']/div/div[3]/div/div[2]/input")).sendKeys("Orcid");
        driver.findElement(By.xpath("//article[@id='Contempo0-0']/div/div[4]/div/div[2]/input")).click();
        driver.findElement(By.xpath("//article[@id='Contempo0-0']/div/div[4]/div/div[2]/input")).clear();
        driver.findElement(By.xpath("//article[@id='Contempo0-0']/div/div[4]/div/div[2]/input")).sendKeys("Boost Your mind body");
        driver.findElement(By.xpath("//article[@id='Contempo0-0']/div/div[5]/div/div[2]/input")).click();
        driver.findElement(By.xpath("//article[@id='Contempo0-0']/div/div[5]/div/div[2]/input")).clear();
        driver.findElement(By.xpath("//article[@id='Contempo0-0']/div/div[5]/div/div[2]/input")).sendKeys("and health with FitBit Luxe");
        driver.findElement(By.linkText("9s")).click();
        driver.findElement(By.id("titleName")).clear();
        driver.findElement(By.id("titleName")).sendKeys("Heart Rate Monitor");
        driver.findElement(By.linkText("13s")).click();
        driver.findElement(By.id("titleName")).clear();
        driver.findElement(By.id("titleName")).sendKeys("FitBitLuxe.com");
        driver.findElement(By.linkText("Next")).click();
        Thread.sleep(2000);
        driver.findElement(By.linkText("Preview")).click();
        Thread.sleep(90000);
        driver.findElement(By.linkText("Back")).click();   
	}

}
