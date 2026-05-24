import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class SwitchTab {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
        driver.findElement(By.xpath("//a[@class='cart-header-navlink blinkingText']")).click();
        Set<String> windows = driver.getWindowHandles();

        for (String window:windows){
            driver.switchTo().window(window);
        }

        System.out.println(driver.getTitle());


    }
}
