package prontopiapkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import java.util.Scanner;

public class Login_without_user_pass {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Username (Email): ");
        String username = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();
        scanner.close();
        WebDriver driver = new ChromeDriver();
       try {
            
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
            driver.get("https://app.prontopia.com/login");
            driver.manage().window().maximize();
            driver.manage().deleteAllCookies();
            WebElement emailBox = driver.findElement(By.id("email"));
            emailBox.clear();
            
            emailBox.sendKeys(username);
            System.out.println("Entered Email: " + username);
            WebElement passwordBox = driver.findElement(By.id("inputPassword"));
            passwordBox.clear();
            passwordBox.sendKeys(password); 
            System.out.println("Entered Password: " + password);
        
            WebElement loginButton = driver.findElement(By.xpath("/html/body/app-root/app-login/section/div/div[2]/div[2]/form/div[3]/div/div/div[1]/div/button"));
            loginButton.click();
            System.out.println("Clicked Login button.");
                      
            Thread.sleep(10000); 

        } 
            catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } 
            catch (Exception e) {
            System.err.println("Test failed with an exception: " + e.getMessage());
            e.printStackTrace();
        } 
            finally {
            driver.quit();
            System.out.println("Browser closed.");
        }
    }
}
