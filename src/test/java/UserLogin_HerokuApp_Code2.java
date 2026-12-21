import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UserLogin_HerokuApp_Code2 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/login");
        WebElement uname = driver.findElement(By.xpath("//label[text()='Username']"));
        System.out.println(uname.getText());
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        WebElement password = driver.findElement(By.xpath("//label[contains(text(),'Password')]"));
        System.out.println(password.getText());
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.className("radius")).click();
        Thread.sleep(3000);
//        driver.findElement(By.xpath("//i[text()=' Logout']")).click();
        WebElement welcomeText=driver.findElement(By.xpath("//h4[starts-with(text(),'Welcome to the Secure')]"));
        System.out.println(welcomeText.getText());
        Thread.sleep(3000);
        driver.findElement(By.xpath("//a[contains(text(),'Elemental Selenium')]")).click();
        Thread.sleep(3000);
        driver.quit();
    }
}
