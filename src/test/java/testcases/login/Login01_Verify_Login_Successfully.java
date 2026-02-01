package testcases.login;

import base.BaseTest;
import drivers.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.NotFoundException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.abstracts.HomePage;
import pages.abstracts.LoginPage;
import pages.factories.PageFactory;
import reports.ExtentReportManager;

import java.time.Duration;

public class Login01_Verify_Login_Successfully extends BaseTest {

    @Test(description = "Verify that user can login successfully with valid account")
    public void Login01_Login_Successfully() {

        String account = "bod@example.com";
        String password = "10203040";

        WebDriver driver = DriverFactory.getDriver();

        HomePage homePage = PageFactory.getHomePage();

        //Step 1: Click on main menu
        LOG.info("Step 1: Click on main menu");
        ExtentReportManager.info("Step 1: Click on main menu");
        homePage.getTopBarNavigation().clickMainMenu();

        //Step 2: Click 'Log In' link on the menu
        LOG.info("Step 2: Click 'Log In' link on the menu");
        ExtentReportManager.info("Step 2: Click 'Log In' link on the menu");
        homePage.getTopBarNavigation().clickLoginMenuItem();

        //Step 3: Enter account
        //Step 4: Enter password
        //Step 5: Click 'Dang Nhap' button
        LOG.info("Step 3: Enter account");
        LOG.info("Step 4: Enter password");
        LOG.info("Step 5: Click 'Dang Nhap' button");
        ExtentReportManager.info("Step 3: Enter account");
        ExtentReportManager.info("Step 4: Enter password");
        ExtentReportManager.info("Step 5: Click 'Dang Nhap' button");
        LoginPage loginPage = PageFactory.getLoginPage();
        loginPage.login(account, password);

        //Step 6: Verify login successfully
        //VP1: Verify Home page displays
        boolean recorded = homePage.isDisplayed();
        Assert.assertTrue(recorded, "Home page is not displayed !");

        //VP2: Verify Logout menu item displays
        homePage.getTopBarNavigation().clickMainMenu();
        boolean isLogoutDisplayed = homePage.getTopBarNavigation().isLogoutItemDisplayed();
        Assert.assertTrue(isLogoutDisplayed, "Logout item is not displayed !");

    }
}
