package tests;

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

public class LoginTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void validLoginShowsSecureArea() {
        login("tomsmith", "SuperSecretPassword!");

        String message = flashMessage();

        assertTrue(message.contains("You logged into a secure area!"));
        assertTrue(driver.getCurrentUrl().contains("/secure"));
    }

    @Test
    public void wrongPasswordShowsError() {
        login("tomsmith", "wrongPassword");

        String message = flashMessage();

        assertTrue(message.contains("Your password is invalid!"));
    }

    @Test
    public void emptyUsernameShowsError() {
        login("", "SuperSecretPassword!");

        String message = flashMessage();

        assertTrue(message.contains("Your username is invalid!"));
    }

    private void login(String username, String password) {
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }

    private String flashMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
        return driver.findElement(By.id("flash")).getText();
    }
}