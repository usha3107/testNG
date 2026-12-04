package testing;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertion {

    @Test
    public void equal() throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com/");
        String actualTitle = driver.getTitle();
        String expectedTitle = "Github";

        Assert.assertEquals(expectedTitle,actualTitle,"Title is mismatched");
        Thread.sleep(3000);
        driver.quit();

    }
}
