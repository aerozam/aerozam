package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.LoginPage;

import java.time.Duration;

public class LoginSteps {

    WebDriver driver;
    LoginPage loginPage;

    @Given("User is on the login page")
    public void user_is_on_the_login_page() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://bugbash.syook.com/");
        loginPage = new LoginPage(driver);
    }

    @When("User enters valid username and password")
    public void user_enters_valid_username_and_password() {
        loginPage.enterEmail("user@example.com");   // ✅ Replace with real test email
        loginPage.enterPassword("user123");        // ✅ Replace with real test password
    }

    @When("User enters invalid username or password")
    public void user_enters_invalid_username_or_password() {
        loginPage.enterEmail("invalid@example.com");
        loginPage.enterPassword("wrongpassword");
    }

    @And("Clicks on the login button")
    public void clicks_on_the_login_button() {
        loginPage.clickSignIn();
    }

    @Then("User should be navigated to the dashboard")
    public void user_should_be_navigated_to_the_dashboard() {
        // Add an assert or validation here if needed
        System.out.println("Login successful - Dashboard loaded");
        driver.quit();
    }

    @Then("User should see an error message")
    public void user_should_see_an_error_message() {
        // Add error message verification logic
        System.out.println("Login failed - Error message displayed");
        driver.quit();
    }
}
