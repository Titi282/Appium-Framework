package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.abstracts.HomePage;
import pages.abstracts.LoginPage;
import pages.factories.PageFactory;

public class LoginSteps {

    HomePage homePage = PageFactory.getHomePage();
    LoginPage loginPage = PageFactory.getLoginPage();

    @Given("user is on the login page")
    public void userIsOnTheLoginPage() {
        System.out.println("Given user is on the login page");
        homePage.getTopBarNavigation().clickMainMenu();
        homePage.getTopBarNavigation().clickLoginMenuItem();
    }

    @When("user login with account {string} and password {string}")
    public void user_login_with_account_and_password(String account, String password) {
        System.out.println("When user login with account {string} and password {string}");
        loginPage.login(account, password);
    }

    @Then("catalog page is displayed")
    public void catalog_page_is_displayed() {
        System.out.println("Then catalog page is displayed");
        boolean recorded = homePage.isDisplayed();
        Assert.assertTrue(recorded, "Home page is not displayed !");
    }

    @Then("logout menu item displayed")
    public void logout_menu_item_displayed() {
        System.out.println("Then logout menu item displayed");
        homePage.getTopBarNavigation().clickMainMenu();
        boolean isLogoutDisplayed = homePage.getTopBarNavigation().isLogoutItemDisplayed();
        Assert.assertTrue(isLogoutDisplayed, "Logout item is not displayed !");
    }

}
