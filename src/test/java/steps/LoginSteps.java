package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import utils.PageInitializer;

import java.time.Duration;

import static org.junit.Assert.assertEquals;

public class LoginSteps extends BaseClass {

    private LoginPage loginPage = PageInitializer.loginPage;

    @Given("user is able to access HRMS application")
    public void user_is_able_to_access_hrms_application() {
        driver = new ChromeDriver();
        driver.get("http://54.198.61.50/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @When("user enters valid username and password")
    public void user_enters_valid_username_and_password() {
        WebElement usernameField = driver.findElement(By.xpath("//*[@name='username']"));
        WebElement passwordField = driver.findElement(By.xpath("//*[@name='password']"));

        usernameField.sendKeys("hrm_user");
        passwordField.sendKeys("Hrm_user@123");
    }

    @When("user clicks on login button")
    public void user_clicks_on_login_button() {
        loginPage.clickLogin();
    }

    @Then("user is able to see dashboard page")
    public void user_is_able_to_see_dashboard_page() {
        assertEquals("Dashboard", loginPage.getDashboardHeaderText());
    }

    // negative
    @When("user enters username {string} and password {string}")
    public void user_enters_username_and_password(String username, String password) {
        loginPage.clearFields();
        loginPage.sendUsername(username);
        loginPage.sendPassword(password);
    }

    @Then("user should see {string} error message")
    public void user_should_see_error_message(String expectedMessage) {
        assertEquals(expectedMessage, loginPage.getErrorMessage());
    }

    @Then("user can attempt to login again")
    public void user_can_attempt_to_login_again() {
        loginPage.clearFields();
    }
}
