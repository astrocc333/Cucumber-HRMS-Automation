package utils;

import pages.LoginPage;
import pages.AddEmployeePage;

public class PageInitializer {

    public static LoginPage loginPage;
    public static AddEmployeePage addEmployeePage;

    public static void initializePageObjects() {
        loginPage = new LoginPage(CommonMethods.driver);
        addEmployeePage = new AddEmployeePage(CommonMethods.driver);
    }
}
