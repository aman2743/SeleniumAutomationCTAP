package AlertsInSelenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AlertCode3 {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver=new FirefoxDriver();
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.get("https://www.hyrtutorials.com/p/alertsdemo.html");
        driver.findElement(By.id("promptBox")).click();
        Thread.sleep(1000);
        Alert al=driver.switchTo().alert();
        al.sendKeys("This is my custom text");
        Thread.sleep(3000);
        al.accept();
        WebElement output=driver.findElement(By.id("output"));
        System.out.println(output.getText());
        Thread.sleep(2000);
        Thread.sleep(2000);
        driver.quit();
    }
}
