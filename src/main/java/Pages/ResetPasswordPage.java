package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ResetPasswordPage extends BasePage {


    public ResetPasswordPage(WebDriver driver) {
        super(driver);
    }

    private By usernameInput = By.id("UserName");
    private By oldPasswordInput = By.id("OldPassword");
    private By newPasswordInput = By.id("NewPassword");
    private By confirmedPasswordInput = By.id("ConfirmPassword");
    private By resetButton = By.id("btnLogin");

    public void enterUsername(String username) {
        type(usernameInput, username);
    }

    public void enterOldPassword(String oldPassword) {
        type(oldPasswordInput, oldPassword);
    }

    public void enterNewPassword(String newPassword) {
        type(newPasswordInput, newPassword);
    }

    public void enterConfirmedPassword(String confirmedPassword) {
        type(confirmedPasswordInput, confirmedPassword);
    }

    public void resetPassword(String username, String oldPassword, String newPassword, String confirmedPassword) {
        enterUsername(username);
        enterOldPassword(oldPassword);
        enterNewPassword(newPassword);
        enterConfirmedPassword(confirmedPassword);
        click(resetButton);
    }
}
