package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddEmployeePage {

    WebDriver driver;

    public AddEmployeePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    @FindBy(xpath = "//span[text()='PIM']")
    @CacheLookup
    public WebElement pimOption;

    @FindBy(xpath = "//a[text()='Add Employee']")
    @CacheLookup
    public WebElement addEmployeeOption;

    @FindBy(name = "firstName")
    @CacheLookup
    public WebElement firstName;

    @FindBy(name = "middleName")
    @CacheLookup
    public WebElement middleName;

    @FindBy(name = "lastName")
    @CacheLookup
    public WebElement lastName;

    @FindBy(name = "employeeId")
    @CacheLookup
    public WebElement employeeId;

    @FindBy(xpath = "//button[@type='submit']")
    @CacheLookup
    public WebElement saveButton;

    @FindBy(xpath = "//h6[text()='Personal Details']")
    @CacheLookup
    public WebElement personalDetailsHeader;

    @FindBy(xpath = "//span[text()='Required']")
    @CacheLookup
    public WebElement requiredFieldError;


    public void clickPimOption() { pimOption.click(); }
    public void clickAddEmployee() { addEmployeeOption.click(); }
    public void enterFirstName(String fname) { firstName.clear(); firstName.sendKeys(fname); }
    public void enterMiddleName(String mname) { middleName.clear(); middleName.sendKeys(mname); }
    public void enterLastName(String lname) { lastName.clear(); lastName.sendKeys(lname); }
    public void enterEmployeeId(String id) { employeeId.clear(); employeeId.sendKeys(id); }
    public void clickSave() { saveButton.click(); }


    public boolean isEmployeeAdded() { return personalDetailsHeader.isDisplayed(); }

    public boolean isRequiredErrorVisible() { return requiredFieldError.isDisplayed(); }
    public String getEmployeeId() { return employeeId.getAttribute("value"); }
}
