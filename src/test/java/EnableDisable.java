import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EnableDisable {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        Thread.sleep(2000);

        String opacity1 = driver.findElement(By.xpath("//div[@id='Div1']")).getAttribute("style");
        System.out.println(opacity1);
        driver.findElement(By.xpath("//label[text()='Round Trip']")).click();
        Thread.sleep(2000);
        String opacity2 = driver.findElement(By.xpath("//div[@id='Div1']")).getAttribute("style");
        System.out.println(opacity2);

        if (opacity2.equalsIgnoreCase("display: block; opacity: 1;")){
            System.out.println("Button is enabled");
        }else {
            System.out.println("Button is disabled");
        }
        driver.quit();
    }
}
