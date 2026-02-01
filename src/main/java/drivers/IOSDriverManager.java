package drivers;


import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import utils.ConfigManager;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class IOSDriverManager extends DriverManager {
    @Override
    public void createDriver() throws MalformedURLException {

        String deviceId = ConfigManager.getProperty("ios.udid");
        String deviceName = ConfigManager.getProperty("ios.deviceName");

        URL serverUrl;
        try {
            serverUrl = new URL("http://127.0.0.1:4723/");
            XCUITestOptions iOSOptions = new XCUITestOptions();
            iOSOptions.setPlatformName("ios");
            iOSOptions.setAutomationName("XCUITest");
            iOSOptions.setDeviceName(deviceName);
            iOSOptions.setUdid(deviceId);
            iOSOptions.setNewCommandTimeout(Duration.ofSeconds(300));
            iOSOptions.setBundleId("com.saucelabs.mydemo.app.ios");

            this.driver = new IOSDriver(serverUrl, iOSOptions);
        } catch (Exception e) {
            throw e;
        }
    }
}
