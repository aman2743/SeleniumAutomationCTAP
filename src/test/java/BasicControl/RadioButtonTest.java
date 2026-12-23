package BasicControl;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class RadioButtonTest {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver=new EdgeDriver();
        driver.manage().window().maximize();
        Thread.sleep(3000);
        driver.get("https://www.hyrtutorials.com/p/basic-controls.html");
        driver.findElement(By.xpath("//input[@id='femalerb']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("(//a[contains(text(),'Eclipse')])[2]")).click();
        Thread.sleep(3000);
        driver.quit();
    }
}
