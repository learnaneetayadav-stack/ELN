package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(8));
    }



    protected void click(By locator) {
        waitForLoaderToDisappear();
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        waitForLoaderToDisappear();
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    protected WebElement find(By locator) {
        waitForLoaderToDisappear();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void selectByVisibleText(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        Select dropdown = new Select(element);
        dropdown.selectByVisibleText(text);
    }


    //Locators for logout funtionality

    private By username = By.xpath("//button[contains(@class,'dropdown-toggle')]");
    private By logoutBtn = By.xpath("//a[normalize-space()='Log off']");
    private By mainMenu = By.xpath("//i[contains(@class,'fa-list')]/parent::*");

    // Ajax Loader
    protected void waitForLoaderToDisappear() {
        By loader = By.id("ajax_loader");
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
        } catch (TimeoutException e) {
            System.out.println("Loader still visible after timeout");
        }
    }

    protected boolean isVisible(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Logout Logic
    public void logout() {
        waitForLoaderToDisappear();

        // Case 1: Username dropdown (PRIMARY path)
        if (isVisible(username)) {
            click(username);
            click(logoutBtn);
            return;
        }

        // Case 2: Menu → logout
        if (isVisible(mainMenu)) {
            click(mainMenu);
            click(logoutBtn);
            return;
        }

        throw new RuntimeException("Logout option not found. " + "Username present: " + isVisible(username) + ", Menu present: " + isVisible(mainMenu));
    }
}
