package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DropdownTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/dropdown");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private Select dropdown() {
        return new Select(driver.findElement(By.id("dropdown")));
    }

    @Test
    public void defaultOptionIsThePlaceholder() {
        assertEquals("Please select an option", dropdown().getFirstSelectedOption().getText());
    }

    @Test
    public void selectingOptionOneByText() {
        dropdown().selectByVisibleText("Option 1");

        assertEquals("Option 1", dropdown().getFirstSelectedOption().getText());
    }

    @Test
    public void selectingOptionTwoByValue() {
        dropdown().selectByValue("2");

        assertEquals("Option 2", dropdown().getFirstSelectedOption().getText());
    }
}