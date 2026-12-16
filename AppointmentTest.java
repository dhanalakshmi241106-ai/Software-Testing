package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class AppointmentTest extends BaseTest {

    @Test
    public void bookAppointmentTest() throws InterruptedException {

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

        Thread.sleep(1000);

        // 5. Select Facility
        Select facility = new Select(
                driver.findElement(By.id("combo_facility"))
        );

        facility.selectByVisibleText(
                "Hongkong CURA Healthcare Center"
        );

        // 6. Select Hospital Readmission
        WebElement readmission =
                driver.findElement(By.id("chk_hospotal_readmission"));

        if (!readmission.isSelected()) {
            readmission.click();
        }

        // 7. Select Medicaid
        driver.findElement(By.id("radio_program_medicaid"))
                .click();

        // 8. Enter Visit Date using JavaScript
        WebElement date =
                driver.findElement(By.id("txt_visit_date"));

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].value='27/12/2016';" +
                "arguments[0].dispatchEvent(new Event('input', {bubbles:true}));" +
                "arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
                date
        );

        // 9. Enter Comment using JavaScript
        WebElement comment =
                driver.findElement(By.id("txt_comment"));

        js.executeScript(
                "arguments[0].value='Please make appointment as soon as possible.';" +
                "arguments[0].dispatchEvent(new Event('input', {bubbles:true}));" +
                "arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
                comment
        );

        // 10. Check values
        String dateValue =
                date.getAttribute("value");

        String commentValue =
                comment.getAttribute("value");

        System.out.println(
                "Date = " + dateValue
        );

        System.out.println(
                "Comment = " + commentValue
        );

        // 11. Verify Date
        Assert.assertEquals(
                dateValue,
                "27/12/2016",
                "Date was not entered correctly!"
        );

        // 12. Verify Comment
        Assert.assertEquals(
                commentValue,
                "Please make appointment as soon as possible.",
                "Comment was not entered correctly!"
        );

        // 13. Verify Readmission
        Assert.assertTrue(
                readmission.isSelected(),
                "Readmission was not selected!"
        );

        // 14. Verify Medicaid
        WebElement medicaid =
                driver.findElement(By.id("radio_program_medicaid"));

        Assert.assertTrue(
                medicaid.isSelected(),
                "Medicaid was not selected!"
        );

        // 15. Book Appointment
        WebElement bookButton =
                driver.findElement(By.id("btn-book-appointment"));

        Assert.assertTrue(
                bookButton.isDisplayed(),
                "Book Appointment button is not displayed!"
        );

        Assert.assertTrue(
                bookButton.isEnabled(),
                "Book Appointment button is not enabled!"
        );

        System.out.println(
                "Book Appointment button is ready."
        );

        // 16. Click Book Appointment
        bookButton.click();

        // 17. Wait
        Thread.sleep(2000);

        // 18. Verify Confirmation Page
        WebElement heading =
                driver.findElement(By.tagName("h2"));

        String headingText =
                heading.getText();

        System.out.println(
                "Page Heading: " + headingText
        );

        // 19. Final verification
        Assert.assertEquals(
                headingText,
                "Appointment Confirmation",
                "Appointment booking failed!"
        );

        System.out.println(
                "================================="
        );

        System.out.println(
                "Appointment booking successful!"
        );

        System.out.println(
                "================================="
        );
    }
}