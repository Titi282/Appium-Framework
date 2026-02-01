package pages.ios.components;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.abstracts.components.NavigationBar;

public class IOSNavigationBar extends NavigationBar {

    @iOSXCUITFindBy(accessibility = "More-tab-item")
    private WebElement mainMenu;

    @iOSXCUITFindBy(accessibility = "LogOut-menu-item")
    private WebElement loginMenuItem;

    @iOSXCUITFindBy(accessibility = "LogOut-menu-item")
    private WebElement logoutMenuItem;

    public IOSNavigationBar(WebDriver driver) {
        super(driver);
    }

    @Override
    public void clickMainMenu() {
        click(mainMenu);
    }

    @Override
    public void clickLoginMenuItem() {
        click(loginMenuItem);
    }

    @Override
    public boolean isLogoutItemDisplayed() {
        return logoutMenuItem.isDisplayed();
    }
}
