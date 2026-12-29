package handlingWindowsInSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class SingleWindowBasedOnTitle {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
        Thread.sleep(2000);
        WebElement uname = driver.findElement(By.id("name"));
        uname.sendKeys("Text at Home page");
        Thread.sleep(1000);
        String parentWindow = driver.getWindowHandle();
        System.out.println(parentWindow);
        Thread.sleep(2000);
        WebElement newWindowButton = driver.findElement(By.xpath("//button[@id='newWindowBtn']"));
        newWindowButton.click();
        String title="Basic Controls - H Y R Tutorials";
        Thread.sleep(1000);
        Set<String> childWindows=driver.getWindowHandles();
        for(String str:childWindows){
            if(str.equals(title)){
                driver.switchTo().window(str);
                Thread.sleep(2000);
                System.out.println(driver.getTitle());
                driver.close();
            }
        }
        Thread.sleep(2000);
        driver.switchTo().window(parentWindow);
        uname.clear();
        uname.sendKeys("New Text at Home page");
        Thread.sleep(2000);
        driver.quit();
    }
}
