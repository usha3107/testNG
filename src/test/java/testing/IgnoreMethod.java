package testing;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class IgnoreMethod {
    @Test
    public void validLogin(){
        System.out.println("login");
    }
    @Ignore
    @Test(enabled = true)
    public void invalidLogin(){
        System.out.println("invalid");
    }
    @Test
    public void forgotPassword(){
        System.out.println("Forgot password");
    }
}
