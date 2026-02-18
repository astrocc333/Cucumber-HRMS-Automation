package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    @FindBy(name = "username")
    @CacheLookup
    public WebElement username;

    @FindBy(name = "password")
    @CacheLookup
    public WebElement password;

    @FindBy(xpath = "//*[@type='submit']")
    @CacheLookup
    public WebElement loginButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void sendUsername(String uname) {
        username.clear();
        username.sendKeys(uname);
    }

    public void sendPassword(String pwd) {
        password.clear();
        password.sendKeys(pwd);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public void clearFields() {
        username.clear();
        password.clear();
    }

    public String getDashboardHeaderText() {
        try {
            return driver.findElement(By.xpath("//h6[text()='Dashboard']")).getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public String getErrorMessage() {
        if (driver.findElements(By.className("oxd-alert-content-text")).size() > 0) {
            return driver.findElement(By.className("oxd-alert-content-text")).getText().trim();
        } else if (driver.findElements(By.xpath("//span[text()='Required']")).size() > 0) {
            return driver.findElement(By.xpath("//span[text()='Required']")).getText().trim();
        }
        return "";
    }
}
