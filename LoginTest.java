package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class LoginTest extends BaseTest {

    // Test Case 1: Valid Login
    @Test
    public void validLoginTest() {

        // Click Make Appointment
        driver.findElement(By.id("btn-make-appointment")).click();

        // Enter valid username
        driver.findElement(By.id("txt-username"))
              .sendKeys("John Doe");

        // Enter valid password
        driver.findElement(By.id("txt-password"))
              .sendKeys("ThisIsNotAPassword");

        // Click Login
        driver.findElement(By.id("btn-login")).click();

        // Verify Appointment page
        boolean appointmentPageDisplayed =
                driver.findElement(By.id("combo_facility")).isDisplayed();

        Assert.assertTrue(
                appointmentPageDisplayed,
                "Login failed!"
        );

        System.out.println("Valid login test passed!");
    }


    // Test Case 2: Invalid Login
    @Test
    public void invalidLoginTest() {

        // Click Make Appointment
        driver.findElement(By.id("btn-make-appointment")).click();

        // Enter invalid username
        driver.findElement(By.id("txt-username"))
              .sendKeys("wronguser");

        // Enter invalid password
        driver.findElement(By.id("txt-password"))
              .sendKeys("wrongpassword");

        // Click Login
        driver.findElement(By.id("btn-login")).click();

        // Get error message
        String errorMessage = driver.findElement(
                By.cssSelector(".text-danger")
        ).getText();

        System.out.println("Error Message: " + errorMessage);

        // Verify error message
        Assert.assertTrue(
                errorMessage.length() > 0,
                "Error message was not displayed!"
        );

        System.out.println("Invalid login test passed!");
    }
}