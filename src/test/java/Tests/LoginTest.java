package Tests;

import Base.BaseTest;
import Pages.CondorResetPasswordPage;
import Pages.LoginPage;
import Pages.ResetPasswordPage;
import Utils.ConfigReader;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class LoginTest extends BaseTest {
    LoginPage loginPage;
    CondorResetPasswordPage condorResetPasswordPage;
    ResetPasswordPage resetPasswordPage;

    @BeforeMethod
    public void init() {
        setup();
        loginPage = new LoginPage(driver);
        condorResetPasswordPage = new CondorResetPasswordPage(driver);
        resetPasswordPage = new ResetPasswordPage(driver);
    }
@Test
    public void verifyLogin(){
        String url = ConfigReader.getInstance().getProperty("url");
        String username = ConfigReader.getInstance().getProperty("username");
        String password = ConfigReader.getInstance().getProperty("password");

        loginPage.login(url, username,password);

        loginPage.logout();
    }


    public void resetPasswordTest() {
        String url = ConfigReader.getInstance().getProperty("url");
        String username = ConfigReader.getInstance().getProperty("username");
        String requestType = ConfigReader.getInstance().getProperty("requestType");
        String condor_username = ConfigReader.getInstance().getProperty("condor_username");
        String condor_url = ConfigReader.getInstance().getProperty("condor_url");
        String password = ConfigReader.getInstance().getProperty("password");

        loginPage.resetPassword(url,username,requestType );

        loginPage.login(condor_url,condor_username,password);

        //condorResetPasswordPage.shareTeamporyPassword(username);
        String tempPassword = condorResetPasswordPage.shareTeamporyPassword(username);
        loginPage.login(url, username, tempPassword);
        resetPasswordPage.resetPassword(username, tempPassword, password, password);

    }
}
