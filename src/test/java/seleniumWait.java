import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class seleniumWait {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.hyrtutorials.com/p/waits-demo.html");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[text()='Add Textbox1']")).click();
        Thread.sleep(4000);
        driver.findElement(By.xpath("(//input[@id='txt1'])[1]")).sendKeys("Custom text");
        Thread.sleep(2000);
        driver.quit();
    }
}
