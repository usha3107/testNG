package testing;

import org.testng.annotations.Test;

// TestNG execute test methods in alphabetical order
//@Test(priority= num) controls the order of execution
// once you provide priority to the test methods, then order of methods is not considered
// priorities can be random numbers(no need to give consecutive numbers
//if you do not provide any priority then the default value is zero
//if the priorities are same then again execute methods in alphabetical order
// negative values are allowed ini priority
//TestNG execute test methods only if they are having @Test annotation

public class Tests1 {
    @Test(priority = 1)
    void openapp(){
        System.out.println("Opening the Application......");
    }
    @Test(priority = 2)
    void login(){
        System.out.println("Login to the application");
    }
    @Test(priority = 3)
    void logout(){
        System.out.println("Logout to the application");
    }
}