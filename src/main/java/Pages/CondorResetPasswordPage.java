package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;


public class CondorResetPasswordPage extends BasePage {

    public CondorResetPasswordPage(WebDriver driver) {
        super(driver);
    }

    //Locators
    private By usersTab = By.xpath("//a[contains(text(), 'Users')]");
    private By passwordRequest = By.cssSelector("a[href='/Organization/GetResetPasswordRequest']");
    private By setPasswordLocator = By.xpath(".//a[contains(text(), 'Set Password')]");
    private By saveBtn = By.xpath("//button[contains(text(), 'Save')]");
    private By okBtn = By.xpath("//button[contains(text(), 'OK')]");



    public String shareTeamporyPassword(String expectedLoginName) {
        click(usersTab);
        click(passwordRequest);

        // Get headers
        WebElement table = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table[contains(@class,'table') and .//thead]")));
        List<WebElement> headers = table.findElements(By.cssSelector("thead th"));

        int loginNameIndex = -1;
        int statusIndex = -1;
        int actionIndex = -1;

        // Identify column indexes
        for (int i = 0; i < headers.size(); i++) {
            String headerText = headers.get(i).getText().trim();
            if (headerText.equalsIgnoreCase("Login Name")) {
                loginNameIndex = i + 1;
            } else if (headerText.equalsIgnoreCase("Status")) {
                statusIndex = i + 1;
            } else if (headerText.equalsIgnoreCase("Action")) {
                actionIndex = i + 1;
            }
        }

        // Validate Indexes
        if (loginNameIndex == -1 || statusIndex == -1 || actionIndex == -1) {
            throw new RuntimeException("Required columns not found");
        }

        //Get all rows
        List<WebElement> rows = table.findElements(By.cssSelector("tbody tr"));

        for (WebElement row : rows) {
            //status
            WebElement statusElement = row.findElement(By.xpath("./td[" + statusIndex + "]//span"));
            String statusTooltip = statusElement.getAttribute("data-original-title");

            // Login Name
            String actualLoginName = row.findElement(By.xpath("./td[" + loginNameIndex + "]")).getText().trim();

            // Condition match
            if (actualLoginName.equalsIgnoreCase(expectedLoginName) && "New".equalsIgnoreCase(statusTooltip)) {

                //Click action button
                WebElement actionBtn = row.findElement(By.xpath("./td[" + actionIndex + "]//button"));
                wait.until(ExpectedConditions.elementToBeClickable(actionBtn)).click();

                //Wait for Dropdown after click in side same row
               WebElement dropdown = wait.until(ExpectedConditions.presenceOfNestedElementLocatedBy(row, By.xpath(".//ul[contains(@class,'dropdown-menu')]")));


                //Find Set Password inside that dropdown
                WebElement setPwd = dropdown.findElement(setPasswordLocator);
                wait.until(ExpectedConditions.elementToBeClickable(setPwd)).click();

                //wait for password field
                WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("NewPassword")));

                String tempPassword = passwordField.getAttribute("value");

                wait.until(ExpectedConditions.elementToBeClickable(saveBtn)).click();
                wait.until(ExpectedConditions.elementToBeClickable(okBtn)).click();


                if (tempPassword == null || tempPassword.isEmpty()) {
                    throw new RuntimeException("Password not generated or not visible in value attribute");
                }

                return tempPassword;
            }
            break;

        }
        throw new RuntimeException("User not found with 'New' status: " + expectedLoginName);

    }

}


