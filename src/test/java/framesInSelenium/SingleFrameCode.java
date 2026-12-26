package framesInSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleFrameCode {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
        WebElement textField=driver.findElement(By.xpath("//input[@id='name']"));
        textField.sendKeys("Text at Home Page");
        Thread.sleep(3000);
        driver.switchTo().frame("frm1");
        Thread.sleep(1000);
        WebElement courseName=driver.findElement(By.xpath("//select[@id='selectnav1']"));
        Select sl=new Select(courseName);
        sl.selectByIndex(2);
        Thread.sleep(2000);
        driver.switchTo().defaultContent();
        textField.clear();
        Thread.sleep(2000);
        textField.sendKeys("Text at Home Page after frame1");
        Thread.sleep(2000);
        driver.quit();

    }
}
