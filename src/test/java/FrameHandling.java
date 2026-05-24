import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class FrameHandling {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
        driver.findElement(By.xpath("//input[@class='frmTextBox']")).sendKeys("Saurabh");
        driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='frm1']")));
        Select select = new Select(driver.findElement(By.xpath("//select[@id='course']")));
        select.selectByVisibleText("Java");
        driver.switchTo().defaultContent();
        driver.findElement(By.xpath("//input[@class='frmTextBox']")).clear();
        driver.findElement(By.xpath("//input[@class='frmTextBox']")).sendKeys("Jadhav");


    }
}
