package testing;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ExampleParameter {

    @Test
    @Parameters({"username", "password"})
    public void test(String username, String password) {

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
    }
}