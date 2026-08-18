package com.orangehrm.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrangeHRMLoginTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setUp() {

        // Start Chrome
        driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Explicit wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Open OrangeHRM login page
        driver.get(
                "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
        );
    }

    @Test
    void validLoginTest() {

        // ==========================================
        // VALID LOGIN TEST
        // ==========================================

        // NAME LOCATOR
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("username")
                )
        ).sendKeys("Admin");

        // CSS SELECTOR LOCATOR
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("input[name='password']")
                )
        ).sendKeys("admin123");

        // XPATH LOCATOR
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[@type='submit']")
                )
        ).click();

        // Verify Dashboard
        boolean dashboardDisplayed =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("//h6[text()='Dashboard']")
                        )
                ).isDisplayed();

        // JUnit Assertion
        assertTrue(
                dashboardDisplayed,
                "Dashboard should be displayed after valid login"
        );
    }


    @Test
    void invalidLoginTest() {

        // ==========================================
        // INVALID LOGIN TEST
        // ==========================================

        // NAME LOCATOR
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("username")
                )
        ).sendKeys("Admin");

        // CSS SELECTOR LOCATOR
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("input[name='password']")
                )
        ).sendKeys("wrongpassword");

        // XPATH LOCATOR
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[@type='submit']")
                )
        ).click();

        // Verify error message
        boolean errorDisplayed =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.xpath(
                                        "//p[contains(@class,'oxd-alert-content-text')]"
                                )
                        )
                ).isDisplayed();

        // JUnit Assertion
        assertTrue(
                errorDisplayed,
                "Error message should be displayed for invalid login"
        );
    }


    @AfterEach
    void tearDown() {

        // Close browser after each test
        if (driver != null) {
            driver.quit();
        }
    }
}