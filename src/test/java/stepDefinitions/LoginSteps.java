package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import pages.LoginPage;
import utils.DriverFactory;
import static org.junit.Assert.*;

public class LoginSteps {
    WebDriver driver;
    LoginPage loginPage;
    WebDriverWait wait;

    @Given("I am on the login page")
    public void i_am_on_the_login_page() throws Exception {
        driver = DriverFactory.getDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        loginPage = new LoginPage(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @When("I enter {string} and {string}")
    public void i_enter_username_and_password(String user, String pass) {
        loginPage.enterUsername(user);
        loginPage.enterPassword(pass);
    }

    @When("I click login")
    public void i_click_login() {
        loginPage.clickLogin();
    }

    @Then("I should see a success message")
    public void i_should_see_a_success_message() {
        String message = loginPage.getSuccessMsg();
        assertTrue(message.contains("Logged In Successfully"));
    }
}
