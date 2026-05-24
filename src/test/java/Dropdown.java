import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
        Thread.sleep(2000);
        driver.navigate().back();
        Thread.sleep(2000);
        driver.navigate().forward();
        driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("learning");
        Thread.sleep(2000);
        WebElement dropDown = driver.findElement(By.xpath("//select[@class='form-control']"));
        Select select = new Select(dropDown);
        select.selectByValue("consult");
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("input[name='terms']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@id='signInBtn']")).click();
        Thread.sleep(4000);
        System.out.println(driver.getTitle());
        driver.close();
    }
}
