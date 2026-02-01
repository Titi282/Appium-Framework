package drivers;

import org.openqa.selenium.WebDriver;

import java.net.MalformedURLException;

public abstract class DriverManager {
    protected WebDriver driver;

    public WebDriver getDriver() {
        return this.driver;
    }

    public abstract void createDriver() throws MalformedURLException;
}
