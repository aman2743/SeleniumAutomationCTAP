package HandleDropDownInSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.sql.SQLOutput;
import java.util.Iterator;
import java.util.List;

public class DropDownCode2 {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
        WebElement dropDown=driver.findElement(By.id("course"));
        Select select=new Select(dropDown);
        List<WebElement> allOptions=select.getOptions();
        Iterator<WebElement> itr=allOptions.iterator();
        while(itr.hasNext()){
            String str = itr.next().getText();
            System.out.println(str);
        }
        driver.quit();
    }
}
