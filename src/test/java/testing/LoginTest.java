
package testing;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {

    @Test
    public void test1() {

        System.out.println("Login Test");

    }

    @Test
    public void test2() {

        System.out.println("Home Page Test");

        Assert.fail("Test Failed");

    }

    @Test
    public void test3() {

        System.out.println("Logout Test");

    }
}
