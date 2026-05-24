import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.beans.PropertyChangeListener;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class Practice {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        //implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        driver.findElement(By.xpath("//input[@id='autocomplete']")).sendKeys("ind");
        List<WebElement> countries = driver.findElements(By.xpath("//li[@class='ui-menu-item']"));

        for (WebElement country:countries){
            if (country.getText().equalsIgnoreCase("india")){
                country.click();
            }
        }
        driver.findElement(By.xpath("//input[@value='radio2']")).click();

        driver.findElement(By.xpath("//input[@id='checkBoxOption2']")).click();

        Select dropdown = new Select(driver.findElement(By.xpath("//select[@id='dropdown-class-example']")));
        dropdown.selectByVisibleText("Option3");

        driver.findElement(By.xpath("//button[@id='openwindow']")).click();
        Set<String> windows = driver.getWindowHandles();

        Iterator it = windows.iterator();

        String parentWindow = (String) it.next();
        String childWindow = (String) it.next();
        driver.switchTo().window(childWindow);

        System.out.println(driver.getTitle());

        driver.close();
        driver.switchTo().window(parentWindow);
//        driver.switchTo().parentFrame();

        driver.findElement(By.xpath("//a[@id='opentab']")).click();

        Set<String> windows1 = driver.getWindowHandles();
        Iterator iterator = windows1.iterator();

        parentWindow = (String) iterator.next();
        childWindow = (String) iterator.next();
        driver.switchTo().window(childWindow);

        System.out.println(driver.getTitle());
        driver.switchTo().window(parentWindow);

        List<WebElement> headers = driver.findElements(By.xpath("//table[@class='table-display']//th"));
        System.out.println(headers.size());
         for (WebElement header:headers){
             String value= header.getText();
             System.out.println(value);
         }

        System.out.println( driver.findElement(By.xpath("//td[text()='Pune']//following-sibling::td")).getText()

        );
        Actions action = new Actions(driver);
       action.moveToElement(driver.findElement(By.xpath("//button[@id='mousehover']"))).build().perform();
       action.click(driver.findElement(By.xpath("//a[text()='Reload']"))).build().perform();





    }
}
