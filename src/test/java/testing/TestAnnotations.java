package testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestAnnotations {

    WebDriver driver;

    @BeforeClass
    public void setUp() throws InterruptedException {

        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://maya.adityauniversity.in/");

        Thread.sleep(3000);
    }

    @Test
    public void run() throws InterruptedException {

        driver.findElement(By.xpath("//a[.='My Maya']")).isDisplayed();

        Thread.sleep(3000);
    }

    @Test(enabled = true)
    public void runned() throws InterruptedException {

        driver.findElement(By.xpath("//a[.='Login']")).click();

        Thread.sleep(5000);
    }

    @AfterClass
    public void explain() {

        if (driver != null) {
            driver.quit();
        }
    }
}