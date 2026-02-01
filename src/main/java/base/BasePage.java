package base;

import constants.WaitTimeOut;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        //Su dung framework design theo huong page factory cua selenium
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(30)), this);
    }

    public WebElement waitForVisibility(WebElement element, long timeOutInSec) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutInSec));
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public WebElement waitForVisibility(WebElement element) {
        return waitForVisibility(element, WaitTimeOut.DEFAULT_TIMEOUT);
    }

    public WebElement waitForVisibilityOfElementLocated(By locator, long timeOutInSec) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutInSec));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator, long timeOutInSec) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutInSec));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement waitForClickable(WebElement element, long timeOutInSec) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutInSec));
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public WebElement waitForPresenceOfElementLocated(By locator, long timeOutInSec) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutInSec));
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public void waitForInvisibilityOfElementLocated(By locator, long timeOutInSec) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutInSec));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * SendKeys action
     * @param locator - Need By locator
     * @param value
     * @param timeOutInSec - time out value in seconds
     */
    public void sendKeys(By locator, String value, long timeOutInSec) {
        WebElement element = waitForVisibilityOfElementLocated(locator, timeOutInSec);
        element.sendKeys(value);
    }

    public void sendKeys(By locator, String value) {
        sendKeys(locator, value, WaitTimeOut.DEFAULT_TIMEOUT);
    }

    public void sendKeys(WebElement element, String value, long timeOutInSec) {
        waitForVisibility(element, timeOutInSec).sendKeys(value);
    }

    public void sendKeys(WebElement element, String value) {
        sendKeys(element, value, WaitTimeOut.DEFAULT_TIMEOUT);
    }

    public void click(WebElement element, long timeOutInSec) {
        WebElement e = waitForClickable(element, timeOutInSec);
        e.click();
    }

    public void click(WebElement element) {
        click(element, WaitTimeOut.DEFAULT_TIMEOUT);
    }

    public void click(By locator, long timeOutInSec) {
        WebElement element = waitForClickable(locator, timeOutInSec);
        element.click();
    }

    public void click(By locator) {
        click(locator, WaitTimeOut.DEFAULT_TIMEOUT);
    }

    /**
     * If isDisplayed is false, action will not wait for visibility
     * Else action will wait for element is presented in DOM before clicking
     * @param locator
     * @param isDisplayed
     * @param timeOutInSec
     */
    public void click(By locator, boolean isDisplayed, long timeOutInSec) {
        if(isDisplayed) {
            click(locator, timeOutInSec);
        } else {
            WebElement element = waitForPresenceOfElementLocated(locator, timeOutInSec);
            element.click();
        }
    }

    public void click(By locator, boolean isDisplayed) {
        click(locator, isDisplayed, WaitTimeOut.DEFAULT_TIMEOUT);
    }

    public String getText(By locator, long timeOutInSec) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutInSec));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return element.getText();
    }

    public String getText(By locator) {
        return getText(locator, WaitTimeOut.DEFAULT_TIMEOUT);
    }
}
