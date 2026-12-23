package BasicControl;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CheckBoxCode {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver=new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://www.hyrtutorials.com/p/basic-controls.html");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//input[@id='englishchbx']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//input[@id='frenchchbx']")).click();
        driver.quit();
    }
}
