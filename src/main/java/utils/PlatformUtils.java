package utils;

import drivers.DriverFactory;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.Platform;

public class PlatformUtils {
    public static boolean isAndroid() {
        AppiumDriver driver = (AppiumDriver) DriverFactory.getDriver();
        Platform platform = driver.getCapabilities().getPlatformName();
        if(platform == Platform.ANDROID)
            return true;
        return false;
    }
}
