package pages.ios;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.abstracts.LoginPage;

public class IOSLoginPage extends LoginPage {

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='User Name']/following-sibling::XCUIElementTypeOther/XCUIElementTypeTextField")
    private WebElement txtAccountLogin;

    @iOSXCUITFindBy(iOSNsPredicate = "type == 'XCUIElementTypeSecureTextField'")
    private WebElement txtPasswordLogin;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`name == \"Login\"`]")
    private WebElement btnLogin;

    public IOSLoginPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void enterAcount(String account) {
        sendKeys(txtAccountLogin, account);
    }

    @Override
    public void enterPassword(String password) {
        sendKeys(txtPasswordLogin, password);
    }

    @Override
    public void clickLogin() {
        click(btnLogin);
    }

    @Override
    public void login(String username, String password) {
        enterAcount(username);
        enterPassword(password);
        clickLogin();
    }
}
