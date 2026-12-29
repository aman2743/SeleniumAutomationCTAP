package handlingWindowsInSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;

public class MultipleWindows {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
        Thread.sleep(2000);
        WebElement uname = driver.findElement(By.id("name"));
        uname.sendKeys("Text at Home page");
        Thread.sleep(1000);
        String parentWindow = driver.getWindowHandle();
//        System.out.println(parentWindow);
        Thread.sleep(2000);
        WebElement newWindowButton = driver.findElement(By.xpath("//button[@id='newWindowsBtn']"));
        newWindowButton.click();
        Thread.sleep(1000);
        String basicControlWindowId=null;
        String xpathPracticeWindowID=null;
        Set<String> childWindows = driver.getWindowHandles();
        Iterator<String> itr = childWindows.iterator();
        while (itr.hasNext()) {
            String winid = itr.next();
            driver.switchTo().window(winid);
            String curl = driver.getCurrentUrl();
            if (curl.contains("basic-controls")) {
                basicControlWindowId = winid;
            } else if (curl.contains("add-padding-to-containers")) {
                xpathPracticeWindowID = winid;
            }
        }
       // Need to work on Xpath practice window
        driver.switchTo().window(xpathPracticeWindowID);
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
        Thread.sleep(2000);
        driver.close();

        //  Need to work on Basic Control window
        driver.switchTo().window(basicControlWindowId);
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
        Thread.sleep(2000);
        driver.close();

       //  Working on Parent window
        driver.switchTo().window(parentWindow);
        uname.clear();
        uname.sendKeys("New Text at Home page");
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
        Thread.sleep(2000);
        driver.quit();
    }
}
