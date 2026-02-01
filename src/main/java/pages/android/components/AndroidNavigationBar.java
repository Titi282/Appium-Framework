package pages.android.components;

import constants.WaitTimeOut;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.abstracts.components.NavigationBar;

public class AndroidNavigationBar extends NavigationBar {

//    private By byMainMenu = By.id("com.saucelabs.mydemoapp.android:id/menuIV");
//    private By byLoginMenuItem = AppiumBy.accessibilityId("Login Menu Item");
//    private By byLogoutMenuItem = AppiumBy.accessibilityId("Logout Menu Item");

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/menuIV")
    private WebElement mainMenu;

    @AndroidFindBy(accessibility = "Login Menu Item")
    private WebElement loginMenuItem;

    @AndroidFindBy(accessibility = "Logout Menu Item")
    private WebElement logoutMenuItem;

    public AndroidNavigationBar(WebDriver driver) {
        super(driver);
    }

    @Override
    public void clickMainMenu() {
//        click(byMainMenu);
        click(mainMenu);
    }

    @Override
    public void clickLoginMenuItem() {
//        click(byLoginMenuItem);
        click(loginMenuItem);
    }

    @Override
    public boolean isLogoutItemDisplayed() {
//        return waitForVisibilityOfElementLocated(byLogoutMenuItem, WaitTimeOut.MEDIUM_TIMEOUT).isDisplayed();
        return logoutMenuItem.isDisplayed();
    }
}
