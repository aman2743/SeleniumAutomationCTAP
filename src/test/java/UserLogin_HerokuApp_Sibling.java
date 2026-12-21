import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UserLogin_HerokuApp_Sibling {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/login");
        driver.findElement(By.xpath("//label[text()='Username']/following-sibling::input")).sendKeys("tomsmith");
        driver.findElement(By.xpath("//button[@class='radius']/preceding-sibling::div[1]/child::div/child::input")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.className("radius")).click();
        Thread.sleep(3000);
//      driver.findElement(By.xpath("//i[text()=' Logout']")).click();
        driver.findElement(By.xpath("(//i[normalize-space(text()='Logout')])[2]")).click();
        Thread.sleep(3000);
        driver.quit();
    }
}
