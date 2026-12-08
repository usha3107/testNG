//
//package testing;
//
//import org.testng.Assert;
//import org.testng.annotations.Test;
//
//public class DependsOnMethods {
//
//    @Test
//    public void login() {
//        System.out.println("Login successful");
//    }
//
//    @Test(dependsOnMethods = {"login"})
//    public void searchProduct() {
//        System.out.println("Product searched");
//    }
//
//    @Test(dependsOnMethods = {"searchProduct"})
//    public void addToCart() {
//        System.out.println("Product added to cart");
//    }
//
//    @Test(dependsOnMethods = {"addToCart"})
//    public void checkout() {
//        System.out.println("Checkout completed");
//    }
//}
 // ANOTHER APPROACH OF DEPENDS ON METHODS TO SEE THE RESULT IF WE WRITE THE METHOD 1 FAILED
package testing;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsOnMethods {

    @Test
    public void login() {
        System.out.println("Login failed");
        Assert.fail("Invalid username or password");
    }

    @Test(dependsOnMethods = {"login"})
    public void searchProduct() {
        System.out.println("Product searched");
    }

    @Test(dependsOnMethods = {"searchProduct"})
    public void addToCart() {
        System.out.println("Product added to cart");
    }

    @Test(dependsOnMethods = {"addToCart"})
    public void checkout() {
        System.out.println("Checkout completed");
    }
}

