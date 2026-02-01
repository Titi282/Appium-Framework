package pages.android;

import constants.WaitTimeOut;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.abstracts.HomePage;

public class AndroidHomePage extends HomePage {

//    private By byLblTitle = By.id("com.saucelabs.mydemoapp.android:id/productTV");

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement lblTitle;

    public AndroidHomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isDisplayed() {
//        return waitForVisibilityOfElementLocated(byLblTitle, WaitTimeOut.MEDIUM_TIMEOUT).isDisplayed();
        return lblTitle.isDisplayed();
    }
}
