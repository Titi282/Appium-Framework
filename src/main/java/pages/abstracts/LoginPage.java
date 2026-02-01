package pages.abstracts;

import org.openqa.selenium.WebDriver;

public abstract class LoginPage extends CommonPage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public abstract void enterAcount(String account);

    public abstract void enterPassword(String password);

    public abstract void clickLogin();

    public abstract void login(String username, String password);
}
