package Utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverFactory {
    // Each thread gets its own browser
    private static  ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver(){

        if(driver.get() == null){
            String browser = ConfigReader.getInstance().getProperty("browser");
            String mode = ConfigReader.getInstance().getProperty("mode");
            String headless = ConfigReader.getInstance().getProperty("headless");

            switch (browser.toLowerCase()){
                case "chrome" :
                    ChromeOptions chromeOptions = new ChromeOptions();
                    if (mode.equalsIgnoreCase("Incognito"))
                    {
                        chromeOptions.addArguments("--incognito");
                    }
                    if (headless.equalsIgnoreCase("true"))
                    {
                        chromeOptions.addArguments("--headless=new");
                    }
                    chromeOptions.addArguments("--start-maximized");
                    driver.set(new ChromeDriver(chromeOptions));
                    break;

                case "edge":
                    EdgeOptions edgeOptions = new EdgeOptions();
                    if (mode.equalsIgnoreCase("inprivate"))
                    {
                        edgeOptions.addArguments("--incognito");
                    }
                    if (headless.equalsIgnoreCase("true"))
                    {
                        edgeOptions.addArguments("--headless=new");
                    }
                    edgeOptions.addArguments("--start-maximized");
                    driver.set(new EdgeDriver(edgeOptions));
                    break;

                case "firefox":
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    if (mode.equalsIgnoreCase("private"))
                    {
                        firefoxOptions.addArguments("-private");
                    }
                    if (headless.equalsIgnoreCase("true"))
                    {
                        firefoxOptions.addArguments("--headless");
                    }
                    firefoxOptions.addArguments("--start-maximized");
                    driver.set(new FirefoxDriver(firefoxOptions));
                    break;

                default:
                    throw new RuntimeException("Browser not supported: " + browser);
            }
        }
        return driver.get();
    }

    public static void quitDriver(){
        if(driver.get()!=null){
            driver.get().quit();
            driver.remove();
        }
    }

}
