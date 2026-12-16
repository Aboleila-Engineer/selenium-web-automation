package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.nio.file.Files;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FileUploadTest {

    private WebDriver driver;
    private File tempFile;

    @BeforeEach
    public void setUp() throws Exception {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/upload");

        tempFile = Files.createTempFile("upload-test-", ".txt").toFile();
        Files.write(tempFile.toPath(), "hello from selenium".getBytes());
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        if (tempFile != null) {
            tempFile.delete();
        }
    }

    private WebElement fileInput() {
        return driver.findElement(By.id("file-upload"));
    }

    private void uploadAndWait() {
        fileInput().sendKeys(tempFile.getAbsolutePath());
        driver.findElement(By.id("file-submit")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("uploaded-files")));
    }

    @Test
    public void chosenFileIsAcceptedByTheInput() {
        fileInput().sendKeys(tempFile.getAbsolutePath());

        assertTrue(fileInput().getAttribute("value").contains(tempFile.getName()));
    }

    @Test
    public void uploadingAFileShowsItsName() {
        uploadAndWait();

        assertEquals(tempFile.getName(), driver.findElement(By.id("uploaded-files")).getText().trim());
    }

    @Test
    public void resultPageShowsSuccessHeading() {
        uploadAndWait();

        String heading = driver.findElement(By.cssSelector("h3")).getText().trim();

        assertEquals("File Uploaded!", heading);
    }
}