package testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import java.time.Duration;

public class herokuapp {
    WebDriver driver;

    @Test
    public void maya() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://maya.adityauniversity.in/sign-in");
        driver.manage().window().maximize();
        driver.findElement(By.name("roll_no")).sendKeys("23MH1A05H8");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        Thread.sleep(3000);
        driver.quit();
    }

    @Test
    public void edge() throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("http://www.google.com");
        Thread.sleep(3000);
        driver.quit();
    }

    @Test
    public void github() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://www.github.com");
        Thread.sleep(3000);
        driver.quit();
    }
}
