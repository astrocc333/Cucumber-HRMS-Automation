package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.CommonMethods;

public class Hooks {

    @Before
    public void setUp() {
        CommonMethods.openBrowserAndLaunchApplication();
        BaseClass.driver = CommonMethods.driver;
    }

    @After
    public void tearDown() {
        CommonMethods.closeBrowser();
    }
}
