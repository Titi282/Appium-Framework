package pages.android;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.abstracts.LoginPage;

public class AndroidLoginPage extends LoginPage {

//    private By byTxtAccountLogin = By.id("com.saucelabs.mydemoapp.android:id/nameET");
//    private By byTxtPasswordLogin = By.id("com.saucelabs.mydemoapp.android:id/passwordET");
//    private By byBtnLogin = By.id("com.saucelabs.mydemoapp.android:id/loginBtn");

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/nameET")
    private WebElement txtAccountLogin;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/passwordET")
    private WebElement txtPasswordLogin;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/loginBtn")
    private WebElement btnLogin;

    public AndroidLoginPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Enter value on account textbox
     * @param account
     */
    public void enterAcount(String account) {
//        sendKeys(byTxtAccountLogin, account);
        sendKeys(txtAccountLogin, account);
    }

    public void enterPassword(String password) {
//        sendKeys(byTxtPasswordLogin, password);
        sendKeys(txtPasswordLogin, password);
    }

    public void clickLogin() {
//        click(byBtnLogin);
        click(btnLogin);
    }

    public void login(String username, String password) {
        enterAcount(username);
        enterPassword(password);
        clickLogin();
    }
}
