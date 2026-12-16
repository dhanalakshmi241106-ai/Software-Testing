package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class LogoutTest extends BaseTest {

    @Test
    public void logoutTest() throws InterruptedException {

        // 1. Click Make Appointment
        driver.findElement(By.id("btn-make-appointment")).click();

        // 2. Enter Username
        driver.findElement(By.id("txt-username"))
                .sendKeys("John Doe");

        // 3. Enter Password
        driver.findElement(By.id("txt-password"))
                .sendKeys("ThisIsNotAPassword");

        // 4. Click Login
        driver.findElement(By.id("btn-login")).click();

        Thread.sleep(1500);

        // 5. Verify Login
        boolean appointmentPage =
                driver.findElement(By.id("combo_facility"))
                        .isDisplayed();

        Assert.assertTrue(
                appointmentPage,
                "Login failed!"
        );

        System.out.println("Login successful!");

        // 6. Click Menu
        WebElement menu =
                driver.findElement(By.id("menu-toggle"));

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].click();",
                menu
        );

        Thread.sleep(1000);

        // 7. Find Logout
        WebElement logout =
                driver.findElement(By.linkText("Logout"));

        // 8. Scroll Logout into view
        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                logout
        );

        Thread.sleep(500);

        // 9. Click Logout using JavaScript
        js.executeScript(
                "arguments[0].click();",
                logout
        );

        Thread.sleep(1500);

        // 10. Verify Login page
        boolean loginPageDisplayed =
                driver.findElement(By.id("txt-username"))
                        .isDisplayed();

        Assert.assertTrue(
                loginPageDisplayed,
                "Logout failed - Login page not displayed!"
        );

        System.out.println("Logout successful!");
    }
}