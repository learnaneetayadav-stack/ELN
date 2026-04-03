package Pages;

import Utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    //Locators
    private By usernameInput = By.id("UserName");
    private By passwordInput = By.id("Password");
    private By loginButton = By.id("btnLogin");
    private By resetPasswordLink = By.xpath("//a[contains(text(),'Reset Password')]");
    private By requestTypeDropdown = By.id("RequestType");
    private By submitBtn = By.xpath("//button[contains(text(), 'Submit')]");
    private By okBtn = By.xpath("//button[@data-bb-handler='ok']");

    // Actions

    public void openLoginPage(String module_url) {
        driver.get(module_url);
    }

    public void enterUsername(String user) {
        type(usernameInput, user);
    }

    public void enterPassword(String pass) {
        type(passwordInput, pass);
    }

    public void clickLogin() {
        click(loginButton);
    }

    public void login(String url, String user, String pass) {
        openLoginPage(url);
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }


    public void resetPassword(String url, String user, String type) {
        openLoginPage(url);
        enterUsername(user);
        click(resetPasswordLink);

        Select select = new Select(find(requestTypeDropdown));
        select.selectByVisibleText(type);

        String selectedText = select.getFirstSelectedOption().getText();
        //System.out.println("Selected Request Type: " + selectedText);

        click(submitBtn);
        //System.out.println("Submit Button Clicked");

        click(okBtn);
        //System.out.println("Alert Accepted");
    }
}
