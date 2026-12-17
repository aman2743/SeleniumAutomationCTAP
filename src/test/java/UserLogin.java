import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UserLogin {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("http://testfire.net/bank/main.jsp");
        Thread.sleep(5000);
        driver.manage().window().maximize();
        WebElement uname = driver.findElement(By.id("uid"));
        uname.sendKeys("jsmith");
        WebElement pwd = driver.findElement(By.id("passw"));
        pwd.sendKeys("Demo1234");
        WebElement submit = driver.findElement(By.name("btnSubmit"));
        submit.click();
//      driver.quit();

    }
}
