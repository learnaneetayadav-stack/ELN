package Base;


import Utils.DriverFactory;
import org.openqa.selenium.WebDriver;

import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = DriverFactory.getDriver();
    }


    public void tearDown(){
        DriverFactory.quitDriver();
    }
}
