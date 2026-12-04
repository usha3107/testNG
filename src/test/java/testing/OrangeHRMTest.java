package testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;


public class OrangeHRMTest {
    WebDriver driver;

@Test(priority = 1)
    void openapp() throws InterruptedException {
    driver =  new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    driver.manage().window().maximize();
    Thread.sleep(3000);
}
@Test(priority = 2)
    void testLogo() throws InterruptedException {
    boolean status = driver.findElement(By.xpath("//img[@alt = 'company-branding']")).isDisplayed();
    Thread.sleep(3000);
    System.out.println(status);
}
@Test(priority = 3)
    void testLogin() throws InterruptedException {
    driver.findElement(By.name("username")).sendKeys("Admin");
    driver.findElement(By.name("password")).sendKeys("admin123");
    driver.findElement(By.cssSelector(".orangehrm-login-button")).click();
    Thread.sleep(3000);
}
@Test(priority = 4)
    void testLogout()
{
    driver.quit();

}
}
