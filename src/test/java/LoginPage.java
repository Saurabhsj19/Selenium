import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.instagram.com/accounts/login/?hl=en");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@class='_aa4b _add6 _ac4d _ap35']")).sendKeys("9673946277");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Believeyou19$");
        Thread.sleep(2000);
        System.out.println(driver.findElement(By.xpath("//span[text()='Log in with Facebook']")).getText());
        driver.findElement(By.xpath("//div[text()='Log in']")).click();
        Thread.sleep(10000);
        driver.quit();
    }
}
