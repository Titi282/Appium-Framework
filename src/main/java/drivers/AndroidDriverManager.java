package drivers;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import utils.ConfigManager;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class AndroidDriverManager extends DriverManager {

    @Override
    public void createDriver() throws MalformedURLException {

        String deviceId = ConfigManager.getProperty("android.udid");
        String androidVersion = ConfigManager.getProperty("android.platformVersion");

        URL serverUrl = null;
        try {
            serverUrl = new URL("http://127.0.0.1:4723/");
            UiAutomator2Options androidOptions = new UiAutomator2Options();
            androidOptions.setPlatformName("Android");
            androidOptions.setAutomationName("UiAutomator2");
            androidOptions.setUdid(deviceId);
            androidOptions.setPlatformVersion(androidVersion);
            androidOptions.setNewCommandTimeout(Duration.ofSeconds(300));
            androidOptions.setAppPackage("com.saucelabs.mydemoapp.android");
            androidOptions.setAppActivity("com.saucelabs.mydemoapp.android.view.activities.SplashActivity");

            this.driver = new AndroidDriver(serverUrl, androidOptions);
        } catch (Exception e) {
            throw e;
        }

        System.out.println(this.driver);
    }
}
