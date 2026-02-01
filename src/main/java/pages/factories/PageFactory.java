package pages.factories;

import drivers.DriverFactory;
import org.openqa.selenium.WebDriver;
import pages.abstracts.HomePage;
import pages.abstracts.LoginPage;
import pages.abstracts.components.NavigationBar;
import pages.android.AndroidHomePage;
import pages.android.AndroidLoginPage;
import pages.android.components.AndroidNavigationBar;
import pages.ios.IOSHomePage;
import pages.ios.IOSLoginPage;
import pages.ios.components.IOSNavigationBar;
import utils.PlatformUtils;

public class PageFactory {
    public static HomePage getHomePage() {
        WebDriver driver = DriverFactory.getDriver();
        if(PlatformUtils.isAndroid()) {
            return new AndroidHomePage(driver);
        } else {
            return new IOSHomePage(driver);
        }
    }

    public static LoginPage getLoginPage() {
        WebDriver driver = DriverFactory.getDriver();
        if(PlatformUtils.isAndroid()) {
            return new AndroidLoginPage(driver);
        } else {
            return new IOSLoginPage(driver);
        }
    }

    public static NavigationBar getNavigationBar() {
        WebDriver driver = DriverFactory.getDriver();
        if(PlatformUtils.isAndroid()) {
            return new AndroidNavigationBar(driver);
        } else {
            return new IOSNavigationBar(driver);
        }
    }
}
