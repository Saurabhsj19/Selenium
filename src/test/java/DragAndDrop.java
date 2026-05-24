import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/demo-site/draganddrop/");

        Actions ac = new Actions(driver);
        ac.dragAndDrop(driver.findElement(By.xpath("//img[@alt='The peaks of High Tatras']")), driver.findElement(By.xpath("//div[@id='trash']")) ).build();
    }

}
