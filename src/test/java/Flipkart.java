import org.checkerframework.checker.units.qual.C;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Set;

public class Flipkart {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

//        driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']")).sendKeys("oneplus buds nord 2r");
//        driver.findElement(By.xpath("//button[@type='submit']")).click();
//        driver.findElement(By.xpath("//a[contains(text(), 'OnePlus Nord Buds 2r in Ear Earbuds')][1]")).click();
//
//        Set<String> windows = driver.getWindowHandles();
//
//        for (String window:windows){
//            driver.switchTo().window(window);
//        }
//
//        driver.findElement(By.xpath("//button[text()='Buy Now']")).click();

    }
}
