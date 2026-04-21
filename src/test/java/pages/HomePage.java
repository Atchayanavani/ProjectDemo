package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * HomePage — Page Object for the page shown after successful login.
 */
public class HomePage {

    private final WebDriver     driver;
    private final WebDriverWait wait;

    private final By logoutButton = By.cssSelector("a[href='/logout']");
    private final By pageHeader   = By.cssSelector("h2");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isLoaded() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton));
            return driver.findElement(logoutButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getHeaderText() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeader));
        return driver.findElement(pageHeader).getText().trim();
    }

    public void clickLogout() {
        driver.findElement(logoutButton).click();
    }
}
