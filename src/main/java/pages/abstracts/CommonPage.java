package pages.abstracts;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import pages.abstracts.components.NavigationBar;
import pages.factories.PageFactory;

public class CommonPage extends BasePage {

    private NavigationBar topBarNavigation;

    public CommonPage(WebDriver driver) {
        super(driver);
        this.topBarNavigation = PageFactory.getNavigationBar();
    }

    public NavigationBar getTopBarNavigation() {
        return this.topBarNavigation;
    }
}
