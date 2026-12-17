import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserLaunch {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new EdgeDriver();
//      ChromeDriver driver = new ChromeDriver();
//        FirefoxDriver driver=new FirefoxDriver();
//        EdgeDriver driver=new EdgeDriver();
        driver.get("https://www.google.com");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        driver.quit();
    }
}
