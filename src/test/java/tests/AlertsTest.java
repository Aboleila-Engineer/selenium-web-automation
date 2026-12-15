package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AlertsTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private Alert waitForAlert() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.alertIsPresent());
    }

    private String resultText() {
        return driver.findElement(By.id("result")).getText();
    }

    @Test
    public void simpleAlertIsAccepted() {
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

        Alert alert = waitForAlert();
        assertEquals("I am a JS Alert", alert.getText());
        alert.accept();

        assertEquals("You successfully clicked an alert", resultText());
    }

    @Test
    public void confirmIsDismissed() {
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

        Alert alert = waitForAlert();
        assertEquals("I am a JS Confirm", alert.getText());
        alert.dismiss();

        assertEquals("You clicked: Cancel", resultText());
    }

    @Test
    public void promptAcceptsTypedText() {
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

        Alert alert = waitForAlert();
        alert.sendKeys("Hello");
        alert.accept();

        assertEquals("You entered: Hello", resultText());
    }
}