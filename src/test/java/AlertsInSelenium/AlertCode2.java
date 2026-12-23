package AlertsInSelenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.sql.SQLOutput;

public class AlertCode2 {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver=new FirefoxDriver();
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.get("https://www.hyrtutorials.com/p/alertsdemo.html");
        driver.findElement(By.id("confirmBox")).click();
        Thread.sleep(1000);
        Alert al=driver.switchTo().alert();
        al.accept();
        WebElement output=driver.findElement(By.id("output"));
        System.out.println(output.getText());
        Thread.sleep(2000);
        driver.quit();
    }
}
