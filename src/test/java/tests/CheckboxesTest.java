package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CheckboxesTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/checkboxes");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private List<WebElement> checkboxes() {
        return driver.findElements(By.cssSelector("#checkboxes input"));
    }

    @Test
    public void firstCheckboxStartsUnchecked() {
        assertFalse(checkboxes().get(0).isSelected());
    }

    @Test
    public void clickingFirstCheckboxChecksIt() {
        checkboxes().get(0).click();

        assertTrue(checkboxes().get(0).isSelected());
    }

    @Test
    public void clickingSecondCheckboxUnchecksIt() {
        assertTrue(checkboxes().get(1).isSelected());

        checkboxes().get(1).click();

        assertFalse(checkboxes().get(1).isSelected());
    }
}