import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FillForm {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
        Thread.sleep(2000);
        driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("learning");
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("input[name='terms']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@id='signInBtn']")).click();
        Thread.sleep(4000);
        System.out.println(driver.getTitle());
//        System.out.println(driver.findElement(By.xpath("//div[contains(@class,'alert')]")).getText());
        driver.close();
    }
}
