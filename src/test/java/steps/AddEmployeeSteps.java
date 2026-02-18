package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pages.AddEmployeePage;
import utils.PageInitializer;

public class AddEmployeeSteps extends BaseClass {

    private AddEmployeePage addEmployeePage = PageInitializer.addEmployeePage;

    @When("user clicks on PIM option")
    public void user_clicks_on_pim_option() {
        WebElement pimOption = driver.findElement(By.xpath("//span[text()='PIM']"));
        pimOption.click();
    }

    @When("user clicks on Add employee option")
    public void user_clicks_on_add_employee_option() {
        WebElement addEmployee = driver.findElement(By.xpath("//a[text()='Add Employee']"));
        addEmployee.click();
    }

    @When("user enters firstname and lastname")
    public void user_enters_firstname_and_lastname() {
        WebElement firstNameLocator=  driver.findElement(By.name("firstName"));
        WebElement lastNameLocator=  driver.findElement(By.name("lastName"));

        firstNameLocator.sendKeys("Clara");
        lastNameLocator.sendKeys("Castro");
    }

    @When("user clicks on save button")
    public void user_clicks_on_save_button() {
        WebElement saveBtn =  driver.findElement(By.xpath("//button[@type='submit']"));
        saveBtn.click();
    }

    @Then("employee added successfully")
    public void employee_added_successfully() {
        Assert.assertTrue(addEmployeePage.isEmployeeAdded());
    }

    @Then("system should generate employee id automatically")
    public void system_should_generate_employee_id_automatically() {
        String generatedId = addEmployeePage.getEmployeeId();
        Assert.assertFalse(generatedId.isEmpty());
        System.out.println("Generated Employee ID: " + generatedId);
    }

    @When("user enters firstname lastname and employee id")
    public void user_enters_firstname_lastname_and_employee_id() {
        addEmployeePage.enterFirstName("Clara");
        addEmployeePage.enterLastName("Castro");
        addEmployeePage.enterEmployeeId("99999");
    }

    @Then("user should see required error message")
    public void user_should_see_required_error_message() {
        Assert.assertTrue(addEmployeePage.isRequiredErrorVisible());
    }

    @Then("employee record should be present in database")
    public void employee_record_should_be_present_in_database() {
        System.out.println("Database verification pending");
    }
}
