package HandleDropDownInSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownCode1 {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
        WebElement dropDown=driver.findElement(By.id("course"));
        Select select=new Select(dropDown);
//      select.selectByIndex(3);
//      select.selectByVisibleText("Javascript");
        select.selectByVisibleText("Java");
        Thread.sleep(2000);
        WebElement ideDropDown=driver.findElement(By.xpath("//select[@id='ide']"));
        Select ideSelect=new Select(ideDropDown);
        Thread.sleep(2000);
        ideSelect.selectByVisibleText("Visual Studio");
        ideSelect.selectByVisibleText("IntelliJ IDEA");
        Thread.sleep(2000);
        ideSelect.deselectByValue("vs");
        Thread.sleep(2000);
        driver.quit();
    }
}
